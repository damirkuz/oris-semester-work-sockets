package ru.kuzdikenov.pixelgame.server.service;

import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.Room;
import ru.kuzdikenov.pixelgame.common.model.User;
import ru.kuzdikenov.pixelgame.common.util.RandomGenerator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RoomService {
    private final Map<String, Room> waitingRooms;
    private final RandomGenerator randomGenerator;

    public RoomService(RandomGenerator randomGenerator) {
        this.randomGenerator = randomGenerator;
        this.waitingRooms = new HashMap<>();
    }

    public void createRoom() {
        String roomCode = randomGenerator.generateRoomCode();
        Room room = new Room(roomCode);
        waitingRooms.put(roomCode, room);
    }

    public boolean enterTheRoom(User user, String roomCode) {
        Room room = getRoomFromWaiting(roomCode);
        if (room == null) {
            return false;
        }
        synchronized (room) {
            if (room.getCountUsers() < DefaultSettings.MAX_USERS_IN_ROOM) {
                room.addUser(user);
                return true;
            }
            return false;
        }
    }

    public void removeUserFromRoom(String roomCode, User user) {
        Room room = getRoomFromWaiting(roomCode);
        room.removeUser(user);
    }

    public void removeRoom(String roomCode) {
        waitingRooms.remove(roomCode);
    }

    public Room getRoomFromWaiting(String roomCode) {
        return waitingRooms.get(roomCode);
    }

    public List<Room> getWaitingRoomList() {
        return new ArrayList<>(waitingRooms.values());
    }
}
