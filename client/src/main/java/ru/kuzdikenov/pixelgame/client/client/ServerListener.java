package ru.kuzdikenov.pixelgame.client.client;


import ru.kuzdikenov.pixelgame.common.dto.RoomDto;

import java.util.List;

public interface ServerListener {
    void onRoomsUpdated(List<RoomDto> roomsDto);
}
