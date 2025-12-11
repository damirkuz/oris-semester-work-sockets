package ru.kuzdikenov.pixelgame.common.util;

import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.Canvas;
import ru.kuzdikenov.pixelgame.common.model.Game;
import ru.kuzdikenov.pixelgame.common.model.User;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class SerializeUtil {

    public String packUser(User user) {
        return user.id() + DefaultSettings.DELIMITER_LEVEL_0 + user.name();
    }

    public User unpackUser(String value) {
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_0), 2);
        return new User(parts[0], parts.length > 1 ? parts[1] : "");
    }

    public String packUsers(List<User> users) {
        if (users == null || users.isEmpty()) return "";
        return users.stream()
                .map(this::packUser)
                .collect(Collectors.joining(DefaultSettings.DELIMITER_LEVEL_1));
    }

    public List<User> unpackUsers(String value) {
        if (value == null || value.isEmpty()) return Collections.emptyList();
        return Arrays.stream(value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_1)))
                .map(this::unpackUser)
                .toList();
    }

    public String packRoom(RoomDto roomDto) {
        String usersPart = packUsers(roomDto.users());
        return roomDto.roomCode() + DefaultSettings.DELIMITER_LEVEL_1 + usersPart;
    }

    public RoomDto unpackRoom(String value) {
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_1), 2);
        String roomCode = parts[0];
        String usersPart = parts.length > 1 ? parts[1] : "";

        List<User> users = unpackUsers(usersPart);
        return new RoomDto(roomCode, users);
    }

    public String packRooms(List<RoomDto> rooms) {
        if (rooms == null || rooms.isEmpty()) return "";
        return rooms.stream()
                .map(this::packRoom)
                .collect(Collectors.joining(DefaultSettings.DELIMITER_LEVEL_2));
    }

    public List<RoomDto> unpackRooms(String value) {
        if (value == null || value.isEmpty()) return Collections.emptyList();
        return Arrays.stream(value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_2)))
                .map(this::unpackRoom)
                .toList();
    }


    public String packGame(Game game) {
        return game.getGameCode()
                + DefaultSettings.DELIMITER_LEVEL_3
                + packUsers(game.getUsers())
                + DefaultSettings.DELIMITER_LEVEL_3
                + packCanvas(game.getCanvas())
                + DefaultSettings.DELIMITER_LEVEL_3
                + game.getDuration();
    }

    public Game unpackGame(String value) {
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_3));

        String gameCode = parts[0];
        List<User> users = unpackUsers(parts[1]);
        Canvas canvas = unpackCanvas(parts[2]);
        int duration = Integer.parseInt(parts[3]);

        return new Game(gameCode, canvas, users, duration);
    }

    private String packCanvas(Canvas canvas) {
        // Например: 10x10:FFFFFF,000000...
        return null;
//        return canvas.toString();
    }

    private Canvas unpackCanvas(String value) {
        return null;
//        return new Canvas(value);
    }
}
