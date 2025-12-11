package ru.kuzdikenov.pixelgame.server.interactclient;

import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.Game;
import ru.kuzdikenov.pixelgame.common.model.User;
import ru.kuzdikenov.pixelgame.common.util.DelimitedParser;
import ru.kuzdikenov.pixelgame.common.util.SerializeUtil;
import ru.kuzdikenov.pixelgame.server.GameServer;
import ru.kuzdikenov.pixelgame.common.interaction.MessageType;
import ru.kuzdikenov.pixelgame.common.model.Room;
import ru.kuzdikenov.pixelgame.server.service.GameService;
import ru.kuzdikenov.pixelgame.server.service.RoomService;
import ru.kuzdikenov.pixelgame.common.util.MessageUtil;

import java.util.List;
import java.util.stream.Collectors;

public class ServerHandler {

    private static final String DELIMITER = DefaultSettings.DELIMITER;
    private static final String DELIMITER_ROOMS = DefaultSettings.DELIMITER_LEVEL_1;

    private final RoomService roomService;
    private final GameService gameService;
    private MessageUtil messageUtil;
    private SerializeUtil serializeUtil;

    public ServerHandler(RoomService roomService, GameService gameService) {
        this.roomService = roomService;
        this.gameService = gameService;
        this.messageUtil = new MessageUtil();
        this.serializeUtil = new SerializeUtil();
    }

    public void handle(GameServer.Client client, String line) {
        MessageType messageType = messageUtil.getMessageType(line);

        switch (messageType) {
            case REGISTER -> handleRegister(client, line);
            case CREATE_ROOM -> handleCreateRoom(client, line);
            case GET_ACTUAL_ROOMS -> handleGetRooms(client, line);
            case JOIN_ROOM -> handleJoinRoom(client, line);
            case LEFT_ROOM -> handleLeftRoom(client, line);
            case GET_ROOM_INFO -> handleGetRoomInfo(client, line);
            case SEND_PIXEL -> handleSendPixel(client, line);
            case START_GAME -> handleStartGame(client, line);
        }
    }

    private void handleLeftRoom(GameServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String roomCode = delimitedParser.getPart(1);

        roomService.removeUserFromRoom(roomCode, client.getUser());
    }

    private void handleGetRoomInfo(GameServer.Client client, String line) {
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

    private void handleRegister(GameServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        User user = new User(delimitedParser.getPart(1));
        client.setUser(user);
    }

    private void handleCreateRoom(GameServer.Client client, String line) {
        roomService.createRoom();
        handleGetRooms(client, line);
    }

    private void handleGetRooms(GameServer.Client client, String line) {

        List<RoomDto> roomDtos = roomService.getWaitingRoomList()
                .stream()
                .map(Room::getRoomDto).toList();

        String rooms = serializeUtil.packRooms(roomDtos);

        client.getOut().println(messageUtil.composeMessage(MessageType.SEND_ACTUAL_ROOMS, rooms));
    }

    private void handleJoinRoom(GameServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String roomCode = delimitedParser.getPart(1);

        boolean entered = roomService.enterTheRoom(client.getUser(), roomCode);

        if (entered) {
            client.getOut().println(messageUtil.composeMessage(MessageType.SEND_JOINED_ROOM, roomCode));
        }
    }

    private void handleSendPixel(GameServer.Client client, String line) {

    }

    private void handleStartGame(GameServer.Client client, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String roomCode = delimitedParser.getPart(1);

        Room room = roomService.getRoomFromWaiting(roomCode);
        Game game = gameService.startGame(room);
        if (game != null) {

        }
    }

    private void sendGameInfo(GameServer.Client client, Game game) {

    }
}
