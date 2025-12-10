package ru.kuzdikenov.pixelgame.common.model;

import java.util.ArrayList;
import java.util.List;

public class Room {
    private List<User> users;
    private String roomCode;

    public Room(String roomCode) {
        this.users = new ArrayList<>();
        this.roomCode = roomCode;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public String getRoomCode() {
        return roomCode;
    }
}
