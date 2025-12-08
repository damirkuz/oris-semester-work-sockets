package ru.kuzdikenov.game.model;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private List<User> users;
    private final Canvas canvas;
    private int duration;

    public Game(Canvas canvas, List<User> users, int duration) {
        this.canvas = canvas;
        this.users = users;
        this.duration = duration;
    }

    public void stop() {}

}
