package ru.kuzdikenov.pixelgame.client.controller;

import ru.kuzdikenov.pixelgame.client.interactserver.ClientService;
import ru.kuzdikenov.pixelgame.client.view.GameView;
import ru.kuzdikenov.pixelgame.client.view.RoomView;
import ru.kuzdikenov.pixelgame.common.model.Game;

public class GameController extends BaseController<GameView> {

    private ClientService clientService;
    private String gameCode;

    public GameController(GameView view, ClientService clientService) {
        super(view);
        this.clientService = clientService;
        init();
    }

    @Override
    public void init() {

    }


    public void showGame(Game game) {
        this.gameCode = gameCode;
        gameApplication.setView(view);
    }
}
