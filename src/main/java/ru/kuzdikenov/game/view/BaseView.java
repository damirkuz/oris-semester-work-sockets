package ru.kuzdikenov.game.view;

import javafx.scene.Parent;
import ru.kuzdikenov.game.GameApplication;
import ru.kuzdikenov.game.model.Game;

public abstract class BaseView {

    private static GameApplication gameApplication;
    private Parent root;

    public GameApplication getGameApplication() {
        if (gameApplication == null) {
            throw new IllegalStateException("GameApplication has not been initialized");
        }
        return gameApplication;
    }

    public static void setGameApplication(GameApplication app) {
        gameApplication = app;
    }

    public Parent getView() {
        if (root == null) {
            root = createView();
        }
        return root;
    }

    public abstract Parent createView();

}
