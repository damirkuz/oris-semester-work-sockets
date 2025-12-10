package ru.kuzdikenov.game.client;

import ru.kuzdikenov.game.DefaultSettings;
import ru.kuzdikenov.game.util.MessageUtil;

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

}
