package ru.kuzdikenov.game.server;

import ru.kuzdikenov.game.DefaultSettings;
import ru.kuzdikenov.game.client.ClientRequest;
import ru.kuzdikenov.game.client.MessageType;
import ru.kuzdikenov.game.dto.RoomDto;
import ru.kuzdikenov.game.model.Room;
import ru.kuzdikenov.game.service.RoomService;
import ru.kuzdikenov.game.util.MessageUtil;

import java.util.List;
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
            case CREATE_ROOM -> handleCreateRoom(client, line);
            case GET_ACTUAL_ROOMS -> handleGetRooms(client, line);
            case JOIN_ROOM -> handleJoinRoom(client, line);
            case SEND_PIXEL -> handleSendPixel(client, line);
            case START_GAME -> handleStartGame(client, line);
        }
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

        client.out.println(messageUtil.composeMessage(MessageType.SEND_ACTUAL_ROOMS, rooms));
    }

    private void handleJoinRoom(GameServer.Client client, String line) {
//        roomService.enterTheRoom();
    }

    private void handleSendPixel(GameServer.Client client, String line) {

    }

    private void handleStartGame(GameServer.Client client, String line) {

    }
}
