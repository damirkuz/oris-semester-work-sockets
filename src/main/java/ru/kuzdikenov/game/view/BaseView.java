package ru.kuzdikenov.game.view;

import javafx.scene.Parent;
import ru.kuzdikenov.game.ApplicationContext;
import ru.kuzdikenov.game.GameApplication;
import ru.kuzdikenov.game.model.Game;

public abstract class BaseView extends ApplicationContext {
    private Parent root;

    public Parent getView() {
        if (root == null) {
            root = createView();
        }
        return root;
    }

    public abstract Parent createView();

}
