package ru.kuzdikenov.pixelgame.client.interactserver;

import ru.kuzdikenov.pixelgame.common.dto.PaintPixelUpdateDto;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.interaction.MessageType;
import ru.kuzdikenov.pixelgame.common.util.MessageUtil;
import ru.kuzdikenov.pixelgame.common.util.SerializeUtil;

public class ClientRequest {

    private static final String DELIMITER = DefaultSettings.DELIMITER;

    private final GameClient gameClient;

    private MessageUtil messageUtil;
    private SerializeUtil serializeUtil;

    public ClientRequest(GameClient gameClient) {
        this.gameClient = gameClient;
        this.messageUtil = new MessageUtil();
        this.serializeUtil = new SerializeUtil();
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

    public void register(String username) {
        gameClient.send(messageUtil.composeMessage(MessageType.REGISTER, username));
    }

    public void getRoomInfo(String roomCode) {
        gameClient.send(messageUtil.composeMessage(MessageType.GET_ROOM_INFO, roomCode));
    }

    public void leftRoom(String roomCode) {
        gameClient.send(messageUtil.composeMessage(MessageType.LEFT_ROOM, roomCode));
    }

    public void leftGame(String gameCode) {
        gameClient.send(messageUtil.composeMessage(MessageType.LEFT_GAME, gameCode));
    }

    public void startGame(String roomCode) {
        gameClient.send(messageUtil.composeMessage(MessageType.START_GAME, roomCode));
    }

    public void paintPixel(PaintPixelUpdateDto paintPixelUpdateDto) {
        gameClient.send(messageUtil.composeMessage(
                MessageType.PAINT_PIXEL,
                serializeUtil.packPaintedPixel(paintPixelUpdateDto)
        ));
    }
}
