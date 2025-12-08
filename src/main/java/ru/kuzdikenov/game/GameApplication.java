package ru.kuzdikenov.game;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import ru.kuzdikenov.game.model.Game;
import ru.kuzdikenov.game.model.Room;
import ru.kuzdikenov.game.view.*;

public class GameApplication extends Application {

    private BorderPane root;

    private ServerConnectView serverConnectView;
    private MenuView menuView;
    private RoomView roomView;
    private GameView gameView;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {

        BaseView.setGameApplication(this);

        serverConnectView = new ServerConnectView();
        menuView = new MenuView();
        roomView = new RoomView();
        gameView = new GameView();

        root = new BorderPane();

        Scene scene = new Scene(root, 400, 400);
        stage.setTitle("Pixel Battle");
        stage.setOnCloseRequest(event -> System.exit(0));
        stage.setScene(scene);

        stage.show();

        setView(serverConnectView);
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
}
