package ru.kuzdikenov.pixelgame.server.interactclient;

import ru.kuzdikenov.pixelgame.common.dto.PaintPixelUpdateDto;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.*;
import ru.kuzdikenov.pixelgame.common.util.DelimitedParser;
import ru.kuzdikenov.pixelgame.common.util.RandomGenerator;
import ru.kuzdikenov.pixelgame.common.util.SerializeUtil;
import ru.kuzdikenov.pixelgame.server.PixelBattleServer;
import ru.kuzdikenov.pixelgame.common.interaction.MessageType;
import ru.kuzdikenov.pixelgame.server.model.UserSession;
import ru.kuzdikenov.pixelgame.server.service.GameService;
import ru.kuzdikenov.pixelgame.server.service.RoomService;
import ru.kuzdikenov.pixelgame.common.util.MessageUtil;

import java.util.List;

public class ServerHandler {

    private static final String DELIMITER = DefaultSettings.DELIMITER;

    private final RoomService roomService;
    private final GameService gameService;
    private final UserSessionManager userSessionManager;
    private final ServerRequest serverRequest;
    private final RandomGenerator randomGenerator;
    private final MessageUtil messageUtil;
    private final SerializeUtil serializeUtil;

    public ServerHandler(RoomService roomService, GameService gameService, UserSessionManager userSessionManager, ServerRequest serverRequest, RandomGenerator randomGenerator) {
        this.roomService = roomService;
        this.gameService = gameService;
        this.userSessionManager = userSessionManager;
        this.serverRequest = serverRequest;
        this.randomGenerator = randomGenerator;
        this.messageUtil = new MessageUtil();
        this.serializeUtil = new SerializeUtil();
    }

    public void handle(PixelBattleServer.Client client, String line) {
        MessageType messageType;
        try {
            messageType = messageUtil.getMessageType(line);
        } catch (IllegalArgumentException e) {
            return;
        }


        switch (messageType) {
            case REGISTER -> handleRegister(client, line);
            case CREATE_ROOM -> handleCreateRoom(client);
            case GET_ACTUAL_ROOMS -> handleGetRooms(client);
            case JOIN_ROOM -> handleJoinRoom(client, line);
            case LEFT_ROOM -> handleLeftRoom(client, line);
            case GET_ROOM_INFO -> handleGetRoomInfo(client, line);
            case PAINT_PIXEL -> handlePaintPixel(line);
            case START_GAME -> handleStartGame(line);
            case LEFT_GAME -> handleLeftGame(client, line);
        }
    }

    private void handlePaintPixel(String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        PaintPixelUpdateDto pixelDto = serializeUtil.unpackPaintedPixel(delimitedParser.getPart(1));

        PixelCanvas canvas = gameService.paintPixel(pixelDto);

        if (canvas != null) {
            declareUsersInGameThatCanvasUpdated(pixelDto, canvas);
        }

    }

    private void handleLeftGame(PixelBattleServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String gameCode = delimitedParser.getPart(1);
        gameService.userLeftGame(gameCode, client.getUser());
    }

    private void handleLeftRoom(PixelBattleServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String roomCode = delimitedParser.getPart(1);

        roomService.removeUserFromRoom(roomCode, client.getUser());

        declareUsersInRoomAboutChanging(roomCode);
    }

    private void handleGetRoomInfo(PixelBattleServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String roomCode = delimitedParser.getPart(1);

        Room room = roomService.getRoomFromWaiting(roomCode);
        if (room == null) {
            return;
        }

        serverRequest.sendRoomInfo(client, room.getRoomDto());
    }

    private void handleRegister(PixelBattleServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        User user = new User(randomGenerator.generateUserId(), delimitedParser.getPart(1));
        userSessionManager.createSession(user, client);
        client.setUser(user);
    }

    private void handleCreateRoom(PixelBattleServer.Client client) {
        roomService.createRoom();
        handleGetRooms(client);
    }

    private void handleGetRooms(PixelBattleServer.Client client) {

        List<RoomDto> roomDtos = roomService.getWaitingRoomList()
                .stream()
                .map(Room::getRoomDto).toList();

        serverRequest.sendActualRooms(client, roomDtos);
    }

    private void handleJoinRoom(PixelBattleServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String roomCode = delimitedParser.getPart(1);

        boolean entered = roomService.enterTheRoom(client.getUser(), roomCode);

        if (entered) {
            declareUsersInRoomAboutChanging(roomCode);
        }
    }

    private void handleStartGame(String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        GameStartConfig gameStartConfig = serializeUtil.unpackGameStartConfig(delimitedParser.getPart(1));

        Room room = roomService.getRoomFromWaiting(gameStartConfig.roomCode());
        roomService.removeRoom(gameStartConfig.roomCode());
        Game game = gameService.startGame(room, gameStartConfig);


        if (game != null) {
            declareUsersInRoomThatGameStarted(game);
        }
    }

    private void declareUsersInRoomAboutChanging(String roomCode) {
        Room room = roomService.getRoomFromWaiting(roomCode);
        for (User user: room.getUsers()) {
            PixelBattleServer.Client client1 = userSessionManager.getSession(user.id()).client();
            serverRequest.sendJoinedRoom(client1, roomCode);
        }
    }

    private void declareUsersInRoomThatGameStarted(Game game) {
        for (User user: game.users()) {
            UserSession userSession = userSessionManager.getSession(user.id());
            serverRequest.sendGameInfo(userSession.client(), game);
        }
    }

    private void declareUsersInGameThatCanvasUpdated(PaintPixelUpdateDto pixelDto, PixelCanvas canvas) {
        Game game = gameService.getGame(pixelDto.gameCode());
        for (User user: game.users()) {
            UserSession userSession = userSessionManager.getSession(user.id());
            serverRequest.sendCanvasUpdate(userSession.client(), canvas);
        }
    }
}
