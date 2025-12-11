package ru.kuzdikenov.pixelgame.client.interactserver;

import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.interaction.MessageType;
import ru.kuzdikenov.pixelgame.common.model.User;
import ru.kuzdikenov.pixelgame.common.util.MessageUtil;

public class ClientRequest {

    private static final String DELIMITER = DefaultSettings.DELIMITER;

    private final GameClient gameClient;

    private MessageUtil messageUtil;

    public ClientRequest(GameClient gameClient) {
        this.gameClient = gameClient;
        this.messageUtil = new MessageUtil();
    }

    public void createRoom() {
        gameClient.send(messageUtil.composeMessage(MessageType.CREATE_ROOM, ""));
    }

    public void getRooms() {
        gameClient.send(messageUtil.composeMessage(MessageType.GET_ACTUAL_ROOMS, ""));
    }

    public void joinRoom(String roomCode) {
        gameClient.send(messageUtil.composeMessage(MessageType.JOIN_ROOM, roomCode));
    }

    public void register(User user) {
        gameClient.send(messageUtil.composeMessage(MessageType.REGISTER, user.name()));
    }

    public void getRoomInfo(String roomCode) {
        gameClient.send(messageUtil.composeMessage(MessageType.GET_ROOM_INFO, roomCode));
    }

    public void leftRoom(String roomCode) {
        gameClient.send(messageUtil.composeMessage(MessageType.LEFT_ROOM, roomCode));
    }

    public void startGame(String roomCode) {
        gameClient.send(messageUtil.composeMessage(MessageType.START_GAME, roomCode));
    }
}
