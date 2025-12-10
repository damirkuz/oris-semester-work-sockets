package ru.kuzdikenov.pixelgame.client.controller;

import ru.kuzdikenov.pixelgame.client.interactserver.ClientService;
import ru.kuzdikenov.pixelgame.client.view.BaseView;
import ru.kuzdikenov.pixelgame.client.view.RoomView;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;

public class RoomController extends BaseController<RoomView> {

    private ClientService clientService;

    public RoomController(RoomView view, ClientService clientService) {
        super(view);
        this.clientService = clientService;
    }

    @Override
    public void init() {

    }

    public void showRoom(String roomCode) {
        clientService.getRoomInfo(roomCode);
        gameApplication.setView(view);
    }

    public void updateRoomInfo(RoomDto roomDto) {

    }

}
