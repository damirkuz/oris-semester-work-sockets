package ru.kuzdikenov.pixelgame.common.model;

import ru.kuzdikenov.pixelgame.common.dto.RoomDto;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Room {
    private final Set<User> users;
    private final String roomCode;

    public Room(String roomCode) {
        this.users = new HashSet<>();
        this.roomCode = roomCode;
    }

    public void addUser(User user) {
        users.add(user);
    }

    public void removeUser(User user) {
        users.remove(user);
    }

    public String getRoomCode() {
        return roomCode;
    }

    public int getCountUsers() {
        return users.size();
    }

    public RoomDto getRoomDto() {
        return new RoomDto(roomCode, new ArrayList<>(users));
    }

    public Set<User> getUsers() {
        return users;
    }
}
