package ru.kuzdikenov.pixelgame.client.client;

import javafx.application.Platform;
import ru.kuzdikenov.pixelgame.client.controller.MenuController;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;

import java.util.List;

public class ClientService implements ServerListener {

    private final ClientRequest clientRequest;
    private MenuController menuController;

    public ClientService(ClientRequest clientRequest) {
        this.clientRequest = clientRequest;
    }

    public void setMenuController(MenuController menuController) {
        this.menuController = menuController;
    }

    public void requestRooms() {
        clientRequest.getRooms();
    }

    public void requestCreateRoom() {
        clientRequest.createRoom();
    }

    public void joinRoom(RoomDto roomDto) {
        clientRequest.joinRoom(roomDto.roomCode());
    }


    @Override
    public void onRoomsUpdated(List<RoomDto> roomDtos) {
        Platform.runLater(() -> menuController.refreshRooms(roomDtos));
    }


}
