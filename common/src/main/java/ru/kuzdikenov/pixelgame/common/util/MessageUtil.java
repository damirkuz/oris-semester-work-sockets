package ru.kuzdikenov.pixelgame.common.util;


import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.interaction.MessageType;

public class MessageUtil {

    private static final String DELIMITER = DefaultSettings.DELIMITER;

    public MessageType getMessageType(String line) {
        DelimitedParser delimitedParser = new DelimitedParser(line, DELIMITER);
        String type = delimitedParser.getPart(0);
        if (type.isEmpty()) {
            System.out.println(line);
            throw new IllegalArgumentException("Пустой messageType");
        }
        return MessageType.valueOf(type);
    }

    public String composeMessage(MessageType messageType, String additional) {
        return messageType.getMessage() +
                DELIMITER +
                additional;
    }


}
