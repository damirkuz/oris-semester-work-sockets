package ru.kuzdikenov.pixelgame.common.model;

import java.util.List;

public record Game(String gameCode, PixelCanvas pixelCanvas, List<User> users, int duration) {

    public PixelCanvas getCanvas() {
        return pixelCanvas;
    }
}
