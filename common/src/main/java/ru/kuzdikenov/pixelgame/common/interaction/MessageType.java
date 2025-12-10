package ru.kuzdikenov.pixelgame.common.interaction;

public enum MessageType {
    REGISTER("REGISTER"),
    CREATE_ROOM("CREATE_ROOM"),
    JOIN_ROOM("JOIN_ROOM"),
    START_GAME("START_GAME"),
    SEND_PIXEL("SEND_PIXEL"),
    SEND_ACTUAL_CANVAS("SEND_ACTUAL_CANVAS"),
    GET_ACTUAL_ROOMS("GET_ACTUAL_ROOMS"),
    SEND_ACTUAL_ROOMS("SEND_ACTUAL_ROOMS"),
    SEND_ROOM_INFO("SEND_ROOM_INFO");

    private final String message;

    MessageType(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}

