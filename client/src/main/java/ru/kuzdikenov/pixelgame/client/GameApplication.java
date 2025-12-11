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
    private ClientService clientService;

    private ServerConnectController connectController;
    private MenuController menuController;
    private RoomController roomController;
    private GameController gameController;


    private Scene scene;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        ApplicationContext.setGameApplication(this);

        serverConnectView = new ServerConnectView();
        menuView = new MenuView();
        roomView = new RoomView();
        gameView = new GameView();

        gameClient = new GameClient(this);
        ClientRequest clientRequest = new ClientRequest(gameClient);
        clientService = new ClientService(clientRequest);

        connectController = new ServerConnectController(serverConnectView, clientService);
        menuController = new MenuController(menuView, clientService);
        roomController = new RoomController(roomView, clientService);
        gameController = new GameController(gameView, clientService);

        clientService.setMenuController(menuController);
        clientService.setRoomController(roomController);
        clientService.setGameController(gameController);

        gameClient.getClientHandler().setClientService(clientService);

        root = new BorderPane();
        scene = new Scene(root, 1000, 1000);
        stage.setTitle("Pixel Battle");
        stage.setOnCloseRequest(event -> System.exit(0));
        stage.setScene(scene);
        stage.show();

        setView(serverConnectView);
    }

    public void showMenu() {
        setView(menuView);
    }

    public void setView(BaseView view) {
        root.setCenter(view.getView());
    }

    public ServerConnectView getServerConnectView() {
        return serverConnectView;
    }

    public MenuView getMenuView() {
        return menuView;
    }

    public RoomView getRoomView() {
        return roomView;
    }

    public GameView getGameView() {
        return gameView;
    }

    public GameClient getGameClient() {
        return gameClient;
    }
}
