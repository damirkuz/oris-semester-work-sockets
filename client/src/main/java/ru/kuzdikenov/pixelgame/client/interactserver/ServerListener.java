package ru.kuzdikenov.pixelgame.client.interactserver;


import ru.kuzdikenov.pixelgame.common.dto.RoomDto;

import java.util.List;

public interface ServerListener {
    void onRoomsUpdated(List<RoomDto> roomsDto);
    void userJoinedRoom(String roomCode);
    void roomInfoReceived(RoomDto roomDto);
}
