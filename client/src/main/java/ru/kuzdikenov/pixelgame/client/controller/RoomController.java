package ru.kuzdikenov.pixelgame.client.controller;

import javafx.scene.control.TextFormatter;
import ru.kuzdikenov.pixelgame.client.interactserver.ClientService;
import ru.kuzdikenov.pixelgame.client.view.RoomView;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.User;


public class RoomController extends BaseController<RoomView> {

    private final ClientService clientService;
    private String roomCode;
    private int gameDuration = DefaultSettings.GAME_DURATION;

    public RoomController(RoomView view, ClientService clientService) {
        super(view);
        this.clientService = clientService;
        init();
    }

    @Override
    public void init() {
        view.getGameDuration().setTextFormatter(new TextFormatter<>(change -> {
            String newText = change.getControlNewText();
            if (newText.matches("\\d*")) {
                return change;
            }
            return null;
        }));
        view.getBackToMenuButton().setOnAction(_ -> leftRoom());
        view.getStartGameButton().setOnAction(_ -> clientService.startGame(roomCode, getGameDuration()));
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

    private void leftRoom() {
        clientService.leftRoom(roomCode);
        gameApplication.showMenu();
    }

    private int getGameDuration() {
        String text = view.getGameDuration().getText();
        if (text != null && !text.isEmpty()) {
            gameDuration = Integer.parseInt(text);
        }
        return gameDuration;
    }

}
