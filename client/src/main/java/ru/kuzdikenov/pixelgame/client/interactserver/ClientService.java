package ru.kuzdikenov.pixelgame.client.interactserver;

import javafx.application.Platform;
import javafx.scene.control.TextField;
import ru.kuzdikenov.pixelgame.client.controller.MenuController;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.model.User;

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

    public void register(User user) {
        clientRequest.register(user);
    }

    @Override
    public void onRoomsUpdated(List<RoomDto> roomDtos) {
        Platform.runLater(() -> menuController.refreshRooms(roomDtos));
    }

}
