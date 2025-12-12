package ru.kuzdikenov.pixelgame.client.controller;

import ru.kuzdikenov.pixelgame.client.interactserver.ClientService;
import ru.kuzdikenov.pixelgame.client.view.MenuView;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;

import java.util.List;

public class MenuController extends BaseController<MenuView> {

    private final ClientService clientService;

    public MenuController(MenuView view, ClientService clientService) {
        super(view);
        this.clientService = clientService;
        init();
    }

    @Override
    public void init() {

        view.getCreateRoomButton().setOnAction(_ -> clientService.createRoom());
        view.getRefreshRoomsButton().setOnAction(_ -> clientService.getRooms());
        view.setEnterRoomHandler(this::onEnterRoomClicked);
    }

    public void refreshRooms(List<RoomDto> roomDtos) {
        view.getRooms().setAll(roomDtos);
    }

    private void onEnterRoomClicked(RoomDto roomDto) {
        clientService.joinRoom(roomDto);
    }
}
