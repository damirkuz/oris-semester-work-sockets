package ru.kuzdikenov.pixelgame.common.util;

import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.User;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class SerializeUtil {

    public String packRoom(RoomDto roomDto) {
        String usersPart = roomDto.users().stream()
                .map(User::name)
                .collect(Collectors.joining(DefaultSettings.DELIMITER_LEVEL_1));
        return roomDto.roomCode() + DefaultSettings.DELIMITER_LEVEL_1 + usersPart;
    }

    public RoomDto unpackRoom(String value) {
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_1));
        String roomCode = parts[0];
        List<User> users = Arrays.stream(parts)
                .skip(1)
                .map(User::new)
                .toList();
        return new RoomDto(roomCode, users);
    }

    public String packRooms(List<RoomDto> rooms) {
        return rooms.stream()
                .map(this::packRoom)
                .collect(Collectors.joining(DefaultSettings.DELIMITER_LEVEL_2));
    }

    public List<RoomDto> unpackRooms(String value) {
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_2));
        return Arrays.stream(parts)
                .map(this::unpackRoom)
                .toList();
    }

}
