package ru.kuzdikenov.pixelgame.common.interaction;

public enum MessageType {
    REGISTER("REGISTER"),
    CREATE_ROOM("CREATE_ROOM"),
    JOIN_ROOM("JOIN_ROOM"),
    LEFT_ROOM("LEFT_ROOM"),
    START_GAME("START_GAME"),
    LEFT_GAME("LEFT_GAME"),
    SEND_GAME_INFO("SEND_GAME_INFO"),
    SEND_GAME_UPDATE("SEND_GAME_UPDATE"),
    SET_PIXEL("SET_PIXEL"),
    SEND_ACTUAL_CANVAS("SEND_ACTUAL_CANVAS"),
    GET_ACTUAL_ROOMS("GET_ACTUAL_ROOMS"),
    SEND_ACTUAL_ROOMS("SEND_ACTUAL_ROOMS"),
    GET_ROOM_INFO("GET_ROOM_INFO"),
    SEND_ROOM_INFO("SEND_ROOM_INFO"),
    SEND_JOINED_ROOM("SEND_JOINED_ROOM");

    private final String message;

    MessageType(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}

