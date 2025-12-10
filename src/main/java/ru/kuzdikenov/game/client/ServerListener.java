package ru.kuzdikenov.game.client;

import ru.kuzdikenov.game.dto.RoomDto;

import java.util.List;

public interface ServerListener {
    void onRoomsUpdated(List<RoomDto> roomsDto);
}
