package ru.kuzdikenov.pixelgame.client.interactserver;

import javafx.application.Platform;
import ru.kuzdikenov.pixelgame.client.controller.MenuController;
import ru.kuzdikenov.pixelgame.client.controller.RoomController;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.model.User;

import java.util.List;

public class ClientService implements ServerListener {

    private final ClientRequest clientRequest;
    private MenuController menuController;
    private RoomController roomController;

    public ClientService(ClientRequest clientRequest) {
        this.clientRequest = clientRequest;
    }

    public void setMenuController(MenuController menuController) {
        this.menuController = menuController;
    }

    public void setRoomController(RoomController roomController) {
        this.roomController = roomController;
    }

    public void getRooms() {
        clientRequest.getRooms();
    }

    public void createRoom() {
        clientRequest.createRoom();
    }

    public void joinRoom(RoomDto roomDto) {
        clientRequest.joinRoom(roomDto.roomCode());
    }

    public void leftRoom(String roomCode) {
        clientRequest.leftRoom(roomCode);
    }

    public void register(User user) {
        clientRequest.register(user);
    }

    public void startGame(String roomCode) {
        clientRequest.startGame(roomCode);
    }

    public void getRoomInfo(String roomCode) {
        clientRequest.getRoomInfo(roomCode);
    }

    @Override
    public void onRoomsUpdated(List<RoomDto> roomDtos) {
        Platform.runLater(() -> menuController.refreshRooms(roomDtos));
    }

    @Override
    public void userJoinedRoom(String roomCode) {
        Platform.runLater(() -> roomController.showRoom(roomCode));
    }

    @Override
    public void roomInfoReceived(RoomDto roomDto) {
        Platform.runLater(() -> roomController.updateRoomInfo(roomDto));
    }

}
