package ru.kuzdikenov.pixelgame.common.interaction;

public enum MessageType {
    REGISTER("REGISTER"),
    CREATE_ROOM("CREATE_ROOM"),
    JOIN_ROOM("JOIN_ROOM"),
    LEFT_ROOM("LEFT_ROOM"),
    START_GAME("START_GAME"),
    LEFT_GAME("LEFT_GAME"),
    SEND_GAME_INFO("SEND_GAME_INFO"),
    SEND_CANVAS_UPDATE("SEND_CANVAS_UPDATE"),
    PAINT_PIXEL("PAINT_PIXEL"),
    SEND_GAME_FINISHED("SEND_GAME_FINISHED"),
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

