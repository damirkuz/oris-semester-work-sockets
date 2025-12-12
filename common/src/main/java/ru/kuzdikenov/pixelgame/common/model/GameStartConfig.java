package ru.kuzdikenov.pixelgame.common.model;

public record GameStartConfig (
        String roomCode,
        int duration
) {
}
