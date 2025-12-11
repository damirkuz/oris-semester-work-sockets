package ru.kuzdikenov.pixelgame.client.interactserver;


import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.interaction.MessageType;
import ru.kuzdikenov.pixelgame.common.model.Game;
import ru.kuzdikenov.pixelgame.common.model.PixelCanvas;
import ru.kuzdikenov.pixelgame.common.util.DelimitedParser;
import ru.kuzdikenov.pixelgame.common.util.MessageUtil;
import ru.kuzdikenov.pixelgame.common.util.SerializeUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ClientHandler {

    private static final String DELIMITER = DefaultSettings.DELIMITER;

    private MessageUtil messageUtil;
    private SerializeUtil serializeUtil;

    private ClientService clientService;

    public void setClientService(ClientService clientService) {
        this.clientService = clientService;
        this.messageUtil = new MessageUtil();
        this.serializeUtil = new SerializeUtil();
    }

    public void handle(GameClient.ClientThread clientThread, String line) {
        MessageType messageType = messageUtil.getMessageType(line);

        switch (messageType) {
            case SEND_ACTUAL_ROOMS -> handleSendRooms(clientThread, line);
            case SEND_JOINED_ROOM -> handleJoinedRoom(clientThread, line);
            case SEND_ROOM_INFO -> handleSendRoomInfo(clientThread, line);
            case SEND_GAME_INFO -> handleSendGameInfo(clientThread, line);
            case SEND_CANVAS_UPDATE -> handleSendCanvasUpdate(clientThread, line);
            case SEND_GAME_FINISHED -> handleSendGameFinished(clientThread, line);
        }
    }

    private void handleSendGameFinished(GameClient.ClientThread clientThread, String line) {
        clientService.gameFinished();
    }

    private void handleSendCanvasUpdate(GameClient.ClientThread clientThread, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        PixelCanvas canvas = serializeUtil.unpackCanvas(delimitedParser.getPart(1));
        clientService.canvasUpdated(canvas);
    }

    private void handleSendGameInfo(GameClient.ClientThread clientThread, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        Game game = serializeUtil.unpackGame(delimitedParser.getPart(1));

        clientService.gameStarted(game);
    }

    private void handleSendRooms(GameClient.ClientThread clientThread, String line) {

        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String rooms = delimitedParser.getPart(1);
        List<RoomDto> roomDtos = new ArrayList<>();
        if (!rooms.isEmpty()) {
            roomDtos = serializeUtil.unpackRooms(rooms);
        }
        clientService.onRoomsUpdated(roomDtos);
    }

    private void handleJoinedRoom(GameClient.ClientThread clientThread, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String roomCode = delimitedParser.getPart(1);
        clientService.userJoinedRoom(roomCode);
    }

    private void handleSendRoomInfo(GameClient.ClientThread clientThread, String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        RoomDto roomDto = serializeUtil.unpackRoom(delimitedParser.getPart(1));

        clientService.roomInfoReceived(roomDto);
    }


}
