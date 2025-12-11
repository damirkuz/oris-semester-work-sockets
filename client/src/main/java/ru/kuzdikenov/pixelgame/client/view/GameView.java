package ru.kuzdikenov.pixelgame.client.view;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;


public class GameView extends BaseView {

    private final Button exitGameButton = new Button("Выйти из игры");

    @Override
    public Parent createView() {
        BorderPane borderPane = new BorderPane();
        borderPane.setRight(exitGameButton);
        return borderPane;
    }
}
