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
    private static final String DELIMITER_ROOMS = DefaultSettings.DELIMITER_LEVEL_1;

    private final RoomService roomService;
    private final GameService gameService;
    private final UserSessionManager userSessionManager;
    private final ServerRequest serverRequest;
    private final RandomGenerator randomGenerator;
    private MessageUtil messageUtil;
    private SerializeUtil serializeUtil;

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
            case CREATE_ROOM -> handleCreateRoom(client, line);
            case GET_ACTUAL_ROOMS -> handleGetRooms(client, line);
            case JOIN_ROOM -> handleJoinRoom(client, line);
            case LEFT_ROOM -> handleLeftRoom(client, line);
            case GET_ROOM_INFO -> handleGetRoomInfo(client, line);
            case PAINT_PIXEL -> handlePaintPixel(client, line);
            case START_GAME -> handleStartGame(client, line);
            case LEFT_GAME -> handleLeftGame(client, line);
        }
    }

    private void handlePaintPixel(PixelBattleServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        PaintPixelUpdateDto pixelDto = serializeUtil.unpackPaintedPixel(delimitedParser.getPart(1));

        PixelCanvas canvas = gameService.paintPixel(pixelDto);

        if (canvas != null) {
            Game game = gameService.getGame(pixelDto.gameCode());
            for (User user: game.getUsers()) {
                UserSession userSession = userSessionManager.getSession(user.id());
                serverRequest.sendCanvasUpdate(userSession.client(), canvas);
            }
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
    }

    private void handleGetRoomInfo(PixelBattleServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String roomCode = delimitedParser.getPart(1);

        Room room = roomService.getRoomFromWaiting(roomCode);
        if (room == null) {
            return;
        }
        RoomDto roomDto = room.getRoomDto();
        client.getOut().println(messageUtil.composeMessage(
                MessageType.SEND_ROOM_INFO, serializeUtil.packRoom(roomDto)
        ));
    }

    private void handleRegister(PixelBattleServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        User user = new User(randomGenerator.generateUserId(), delimitedParser.getPart(1));
        userSessionManager.createSession(user, client);
        client.setUser(user);
    }

    private void handleCreateRoom(PixelBattleServer.Client client, String line) {
        roomService.createRoom();
        handleGetRooms(client, line);
    }

    private void handleGetRooms(PixelBattleServer.Client client, String line) {

        List<RoomDto> roomDtos = roomService.getWaitingRoomList()
                .stream()
                .map(Room::getRoomDto).toList();

        String rooms = serializeUtil.packRooms(roomDtos);

        client.getOut().println(messageUtil.composeMessage(MessageType.SEND_ACTUAL_ROOMS, rooms));
    }

    private void handleJoinRoom(PixelBattleServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String roomCode = delimitedParser.getPart(1);

        boolean entered = roomService.enterTheRoom(client.getUser(), roomCode);

        if (entered) {
            client.getOut().println(messageUtil.composeMessage(MessageType.SEND_JOINED_ROOM, roomCode));
        }
    }

    private void handleStartGame(PixelBattleServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String roomCode = delimitedParser.getPart(1);

        Room room = roomService.getRoomFromWaiting(roomCode);
        roomService.removeRoom(roomCode);
        Game game = gameService.startGame(room);


        if (game != null) {
            for (User user: game.getUsers()) {
                UserSession userSession = userSessionManager.getSession(user.id());
                serverRequest.sendGameInfo(userSession.client(), game);
            }
        }
    }
}
