package ru.kuzdikenov.game.controller;

import ru.kuzdikenov.game.client.ClientService;
import ru.kuzdikenov.game.dto.RoomDto;
import ru.kuzdikenov.game.view.MenuView;

import java.util.List;

public class MenuController extends BaseController {

    private final MenuView view;
    private final ClientService clientService;

    public MenuController(MenuView view, ClientService clientService) {
        this.view = view;
        this.clientService = clientService;
        init();
    }

    @Override
    public void init() {

        view.getCreateRoomButton().setOnAction(e -> {
            clientService.requestCreateRoom();
        });
        view.setEnterRoomHandler(roomDto -> onEnterRoomClicked(roomDto));
    }

    public void refreshRooms(List<RoomDto> roomDtos) {
        view.getRooms().setAll(roomDtos);
    }

    private void onEnterRoomClicked(RoomDto roomDto) {
        clientService.joinRoom(roomDto);
    }
}
