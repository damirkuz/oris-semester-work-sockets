package ru.kuzdikenov.pixelgame.common.model;

import java.util.List;

public class Game {
    private final String gameCode;
    private List<User> users;
    private final PixelCanvas pixelCanvas;
    private int duration;

    public Game(String gameCode, PixelCanvas pixelCanvas, List<User> users, int duration) {
        this.gameCode = gameCode;
        this.pixelCanvas = pixelCanvas;
        this.users = users;
        this.duration = duration;
    }

    public List<User> getUsers() {
        return users;
    }

    public String getGameCode() {
        return gameCode;
    }

    public PixelCanvas getCanvas() {
        return pixelCanvas;
    }

    public int getDuration() {
        return duration;
    }
}
