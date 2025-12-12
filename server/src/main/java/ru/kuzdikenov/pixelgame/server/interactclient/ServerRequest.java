package ru.kuzdikenov.pixelgame.server.interactclient;

import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.interaction.MessageType;
import ru.kuzdikenov.pixelgame.common.model.Game;
import ru.kuzdikenov.pixelgame.common.model.PixelCanvas;
import ru.kuzdikenov.pixelgame.common.util.MessageUtil;
import ru.kuzdikenov.pixelgame.common.util.SerializeUtil;
import ru.kuzdikenov.pixelgame.server.PixelBattleServer;

import java.util.List;

public class ServerRequest {

    private final MessageUtil messageUtil;
    private final SerializeUtil serializeUtil;

    public ServerRequest() {
        this.messageUtil = new MessageUtil();
        this.serializeUtil = new SerializeUtil();
    }

    public void sendGameInfo(PixelBattleServer.Client client, Game game) {
        client.getOut().println(messageUtil.composeMessage(
                MessageType.SEND_GAME_INFO, serializeUtil.packGame(game)
        ));
    }

    public void sendCanvasUpdate(PixelBattleServer.Client client, PixelCanvas pixelCanvas) {
        client.getOut().println(messageUtil.composeMessage(
                MessageType.SEND_CANVAS_UPDATE, serializeUtil.packCanvas((pixelCanvas))
        ));
    }

    public void sendGameFinish(PixelBattleServer.Client client) {
        client.getOut().println(messageUtil.composeMessage(
                MessageType.SEND_GAME_FINISHED, ""
        ));
    }

    public void sendRoomInfo(PixelBattleServer.Client client, RoomDto roomDto) {
        client.getOut().println(messageUtil.composeMessage(
                MessageType.SEND_ROOM_INFO, serializeUtil.packRoom(roomDto)
        ));
    }

    public void sendJoinedRoom(PixelBattleServer.Client client, String roomCode) {
        client.getOut().println(messageUtil.composeMessage(MessageType.SEND_JOINED_ROOM, roomCode));
    }

    public void sendActualRooms(PixelBattleServer.Client client, List<RoomDto> roomDtos) {
        client.getOut().println(messageUtil.composeMessage(MessageType.SEND_ACTUAL_ROOMS, serializeUtil.packRooms(roomDtos)));
    }



}
