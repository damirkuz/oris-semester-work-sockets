package ru.kuzdikenov.pixelgame.client.interactserver;


import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.model.Game;
import ru.kuzdikenov.pixelgame.common.model.PixelCanvas;

import java.util.List;

public interface ServerListener {
    void onRoomsUpdated(List<RoomDto> roomsDto);
    void userJoinedRoom(String roomCode);
    void roomInfoReceived(RoomDto roomDto);
    void gameStarted(Game game);
    void canvasUpdated(PixelCanvas canvas);
    void gameFinished();
}
