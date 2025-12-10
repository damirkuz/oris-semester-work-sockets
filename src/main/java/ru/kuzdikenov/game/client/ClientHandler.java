package ru.kuzdikenov.game.client;

import ru.kuzdikenov.game.DefaultSettings;
import ru.kuzdikenov.game.dto.RoomDto;
import ru.kuzdikenov.game.util.DelimitedParser;
import ru.kuzdikenov.game.util.MessageUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ClientHandler {

    private static final String DELIMITER = DefaultSettings.DELIMITER;
    private static final String DELIMITER_ROOMS = DefaultSettings.DELIMITER_ROOMS;

    private MessageUtil messageUtil;

    private ClientService clientService;

    public void setClientService(ClientService clientService) {
        this.clientService = clientService;
        this.messageUtil = new MessageUtil();
    }

    public void handle(GameClient.ClientThread clientThread, String line) {
        MessageType messageType = messageUtil.getMessageType(line);

        switch (messageType) {
            case SEND_ACTUAL_ROOMS -> handleSendRooms(clientThread, line);

        }
    }

    public void handleSendRooms(GameClient.ClientThread clientThread, String line) {

        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String rooms = delimitedParser.getPart(1);
        if (!rooms.isEmpty()) {
            List<RoomDto> roomDtos = Arrays.stream(rooms.split(DELIMITER_ROOMS))
                    .map(RoomDto::new)
                    .toList();
            clientService.onRoomsUpdated(roomDtos);
        }
    }


}
