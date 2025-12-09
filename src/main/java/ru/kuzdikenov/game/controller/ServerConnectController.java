package ru.kuzdikenov.game.controller;

import ru.kuzdikenov.game.client.GameClient;
import ru.kuzdikenov.game.model.User;
import ru.kuzdikenov.game.view.ServerConnectView;

public class ServerConnectController extends BaseController {

    private ServerConnectView view;

    public ServerConnectController(ServerConnectView serverConnectView) {
        this.view = serverConnectView;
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

        gameApplication.setView(gameApplication.getMenuView());
    }
}
