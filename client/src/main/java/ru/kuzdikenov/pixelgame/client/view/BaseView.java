package ru.kuzdikenov.pixelgame.client.view;

import javafx.scene.Parent;
import ru.kuzdikenov.pixelgame.client.ApplicationContext;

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
