package ru.kuzdikenov.pixelgame.client;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import ru.kuzdikenov.pixelgame.client.controller.GameController;
import ru.kuzdikenov.pixelgame.client.controller.RoomController;
import ru.kuzdikenov.pixelgame.client.interactserver.ClientRequest;
import ru.kuzdikenov.pixelgame.client.interactserver.ClientService;
import ru.kuzdikenov.pixelgame.client.interactserver.GameClient;
import ru.kuzdikenov.pixelgame.client.controller.MenuController;
import ru.kuzdikenov.pixelgame.client.controller.ServerConnectController;
import ru.kuzdikenov.pixelgame.client.view.*;

public class GameApplication extends Application {

    private BorderPane root;

    private ServerConnectView serverConnectView;
    private MenuView menuView;
    private RoomView roomView;
    private GameView gameView;

    private GameClient gameClient;


    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        ApplicationContext.setGameApplication(this);

        serverConnectView = new ServerConnectView();
        menuView = new MenuView();
        roomView = new RoomView();
        gameView = new GameView();

        gameClient = new GameClient();
        ClientService clientService = getClientService();

        gameClient.getClientHandler().setClientService(clientService);

        root = new BorderPane();
        Scene scene = new Scene(root, 1000, 1000);
        stage.setTitle("Pixel Battle");
        stage.setOnCloseRequest(_ -> System.exit(0));
        stage.setScene(scene);
        stage.show();

        setView(serverConnectView);
    }

    private ClientService getClientService() {
        ClientRequest clientRequest = new ClientRequest(gameClient);
        ClientService clientService = new ClientService(clientRequest);

        ServerConnectController connectController = new ServerConnectController(serverConnectView, clientService);
        MenuController menuController = new MenuController(menuView, clientService);
        RoomController roomController = new RoomController(roomView, clientService);
        GameController gameController = new GameController(gameView, clientService);

        clientService.setMenuController(menuController);
        clientService.setRoomController(roomController);
        clientService.setGameController(gameController);
        return clientService;
    }

    public void showMenu() {
        setView(menuView);
    }

    public void setView(BaseView view) {
        root.setCenter(view.getView());
    }


    public GameClient getGameClient() {
        return gameClient;
    }
}
