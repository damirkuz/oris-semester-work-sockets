package ru.kuzdikenov.game;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import ru.kuzdikenov.game.client.GameClient;
import ru.kuzdikenov.game.controller.MenuController;
import ru.kuzdikenov.game.controller.ServerConnectController;
import ru.kuzdikenov.game.model.Game;
import ru.kuzdikenov.game.model.Room;
import ru.kuzdikenov.game.service.RoomService;
import ru.kuzdikenov.game.util.RandomGenerator;
import ru.kuzdikenov.game.view.*;

import java.util.Random;

public class GameApplication extends Application {

    private BorderPane root;

    private ServerConnectView serverConnectView;
    private MenuView menuView;
    private RoomView roomView;
    private GameView gameView;

    private GameClient gameClient;

    private RoomService roomService;

    private MenuController menuController;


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

        roomService = new RoomService(new RandomGenerator(new Random()));

        menuController = new MenuController(menuView, roomService);

        root = new BorderPane();
        scene = new Scene(root, 1000, 1000);
        stage.setTitle("Pixel Battle");
        stage.setOnCloseRequest(event -> System.exit(0));
        stage.setScene(scene);
        stage.show();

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

    public RoomService getRoomService() {
        return roomService;
    }
}
