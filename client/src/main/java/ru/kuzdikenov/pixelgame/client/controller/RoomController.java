package ru.kuzdikenov.pixelgame.client.controller;

import ru.kuzdikenov.pixelgame.client.interactserver.ClientService;
import ru.kuzdikenov.pixelgame.client.view.RoomView;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.model.User;

import java.util.Collection;

public class RoomController extends BaseController<RoomView> {

    private ClientService clientService;
    private String roomCode;

    public RoomController(RoomView view, ClientService clientService) {
        super(view);
        this.clientService = clientService;
        init();
    }

    @Override
    public void init() {
        view.getBackToMenuButton().setOnAction(e -> leftRoom(roomCode));
        view.getStartGameButton().setOnAction(e -> clientService.);
    }

    public void showRoom(String roomCode) {
        clientService.getRoomInfo(roomCode);
        view.getRoomCode().setText("Код комнаты: " + roomCode);
        this.roomCode = roomCode;
        gameApplication.setView(view);
    }

    public void updateRoomInfo(RoomDto roomDto) {
        view.getUsers().setAll(roomDto.users().stream().map(User::name).toList());
    }

    private void leftRoom(String roomCode) {
        clientService.leftRoom(roomCode);
        gameApplication.showMenu();
    }

}
