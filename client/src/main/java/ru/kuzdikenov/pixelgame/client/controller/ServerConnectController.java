package ru.kuzdikenov.pixelgame.client.controller;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import ru.kuzdikenov.pixelgame.client.interactserver.ClientService;
import ru.kuzdikenov.pixelgame.client.view.ServerConnectView;
import ru.kuzdikenov.pixelgame.common.model.User;

public class ServerConnectController extends BaseController<ServerConnectView> {

    private final ClientService clientService;
    BooleanProperty hasConnectionError;

    public ServerConnectController(ServerConnectView serverConnectView, ClientService clientService) {
        super(serverConnectView);
        this.clientService = clientService;
        this.hasConnectionError = new SimpleBooleanProperty(false);
        init();
    }

    @Override
    public void init() {
        view.getConnectButton().setOnAction(event -> onConnectClicked());
        view.getErrorLabel().visibleProperty().bind(hasConnectionError);
        view.getErrorLabel().managedProperty().bind(hasConnectionError);
    }

    private void onConnectClicked() {
        String host = view.getHost().getText();
        int port;
        try {
            port = Integer.parseInt(view.getPort().getText());
        } catch (NumberFormatException e) {
            hasConnectionError.setValue(true);
            return;
        }
        if (!gameApplication.getGameClient().connect(host, port)) {
            hasConnectionError.setValue(true);
            return;
        }

        clientService.register(new User(view.getName().getText()));
        clientService.getRooms();
        gameApplication.setView(gameApplication.getMenuView());
    }
}
