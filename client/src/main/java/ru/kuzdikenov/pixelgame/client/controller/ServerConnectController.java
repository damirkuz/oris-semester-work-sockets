package ru.kuzdikenov.pixelgame.client.controller;

import ru.kuzdikenov.pixelgame.client.client.ClientService;
import ru.kuzdikenov.pixelgame.client.client.GameClient;
import ru.kuzdikenov.pixelgame.client.view.ServerConnectView;
import ru.kuzdikenov.pixelgame.common.model.User;

public class ServerConnectController extends BaseController {

    private ServerConnectView view;
    private final ClientService clientService;

    public ServerConnectController(ServerConnectView serverConnectView, ClientService clientService) {
        this.view = serverConnectView;
        this.clientService = clientService;
        init();
    }

    @Override
    public void init() {
        view.getConnectButton().setOnAction(event -> onConnectClicked());
    }

    private void onConnectClicked() {
        User user = new User(view.getName().getText(), view.getHost().getText(), Integer.parseInt(view.getPort().getText()));
        GameClient gameClient = gameApplication.getGameClient();
        gameClient.setUser(user);
        gameClient.start();

        clientService.requestRooms();
        gameApplication.setView(gameApplication.getMenuView());
    }
}
