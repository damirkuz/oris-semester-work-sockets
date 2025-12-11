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

        view.getCreateRoomButton().setOnAction(e -> {
            clientService.createRoom();
        });
        view.getRefreshRoomsButton().setOnAction(event -> clientService.getRooms());
        view.setEnterRoomHandler(roomDto -> onEnterRoomClicked(roomDto));
    }

    public void refreshRooms(List<RoomDto> roomDtos) {
        System.out.println(roomDtos);
        view.getRooms().setAll(roomDtos);
    }

    private void onEnterRoomClicked(RoomDto roomDto) {
        clientService.joinRoom(roomDto);
    }
}
