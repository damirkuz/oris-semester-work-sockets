package ru.kuzdikenov.pixelgame.server.interactclient;

import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.User;
import ru.kuzdikenov.pixelgame.common.util.DelimitedParser;
import ru.kuzdikenov.pixelgame.server.GameServer;
import ru.kuzdikenov.pixelgame.common.interaction.MessageType;
import ru.kuzdikenov.pixelgame.common.model.Room;
import ru.kuzdikenov.pixelgame.server.service.RoomService;
import ru.kuzdikenov.pixelgame.common.util.MessageUtil;

import java.util.stream.Collectors;

public class ServerHandler {

    private static final String DELIMITER = DefaultSettings.DELIMITER;
    private static final String DELIMITER_ROOMS = DefaultSettings.DELIMITER_ROOMS;

    private RoomService roomService;
    private MessageUtil messageUtil;

    public ServerHandler(RoomService roomService) {
        this.roomService = roomService;
        this.messageUtil = new MessageUtil();
    }

    public void handle(GameServer.Client client, String line) {
        MessageType messageType = messageUtil.getMessageType(line);

        switch (messageType) {
            case REGISTER -> handleRegister(client, line);
            case CREATE_ROOM -> handleCreateRoom(client, line);
            case GET_ACTUAL_ROOMS -> handleGetRooms(client, line);
            case JOIN_ROOM -> handleJoinRoom(client, line);
            case SEND_PIXEL -> handleSendPixel(client, line);
            case START_GAME -> handleStartGame(client, line);
        }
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
        String rooms = roomService.getWaitingRoomList()
                .stream()
                .map(Room::getRoomCode)
                .collect(Collectors.joining(DELIMITER_ROOMS));

        client.getOut().println(messageUtil.composeMessage(MessageType.SEND_ACTUAL_ROOMS, rooms));
    }

    private void handleJoinRoom(GameServer.Client client, String line) {
//        roomService.enterTheRoom();
    }

    private void handleSendPixel(GameServer.Client client, String line) {

    }

    private void handleStartGame(GameServer.Client client, String line) {

    }
}
