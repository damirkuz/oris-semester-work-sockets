package ru.kuzdikenov.pixelgame.common.dto;

import ru.kuzdikenov.pixelgame.common.model.User;

import java.util.List;

public record RoomDto(
        String roomCode,
        List<User> users
) {
}
