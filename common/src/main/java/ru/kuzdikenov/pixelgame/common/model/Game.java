package ru.kuzdikenov.pixelgame.common.model;

import java.util.List;

public class Game {
    private final String gameCode;
    private List<User> users;
    private final Canvas canvas;
    private int duration;

    public Game(String gameCode, Canvas canvas, List<User> users, int duration) {
        this.gameCode = gameCode;
        this.canvas = canvas;
        this.users = users;
        this.duration = duration;
    }

    public List<User> getUsers() {
        return users;
    }

    public String getGameCode() {
        return gameCode;
    }

    public Canvas getCanvas() {
        return canvas;
    }

    public int getDuration() {
        return duration;
    }
}
