package ru.kuzdikenov.game.controller;

import javafx.scene.control.Button;
import ru.kuzdikenov.game.service.RoomService;
import ru.kuzdikenov.game.view.MenuView;

public class MenuController extends BaseController {

    private final MenuView view;
    // TODO: надо roomService тут поменять на обращение к серверу
    private final RoomService roomService;

    public MenuController(MenuView view, RoomService roomService) {
        this.view = view;
        this.roomService = roomService;
        init();
    }

    @Override
    public void init() {
        refreshRooms();

        view.getCreateRoomButton().setOnAction(e -> {
            roomService.createRoom();
            refreshRooms();
        });
        view.getRefreshRoomsButton().setOnAction(event -> {
            refreshRooms();
        });
    }

    private void refreshRooms() {
        view.getRooms().setAll(roomService.getWaitingRoomList());
    }
}
