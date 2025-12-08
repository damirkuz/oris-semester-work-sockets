package ru.kuzdikenov.game.view;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.shape.Box;
import javafx.scene.text.Text;
import ru.kuzdikenov.game.model.User;


public class ServerConnectView extends BaseView {

    @Override
    public Parent createView() {
        Pane root = new AnchorPane();
        VBox vBox = new VBox(5);

        Label nameLabel = new Label("Имя:");
        TextField name = new TextField();
        Label hostLabel = new Label("Хост:");
        TextField host = new TextField();
        Label portLabel = new Label("Порт:");
        TextField port = new TextField();

        Button button = new Button("Подключиться");

        button.setOnAction(event -> {
            // TODO: реализовать проброс значений пользователя дальше


            getGameApplication().setView(getGameApplication().getMenuView());
        });

        vBox.getChildren().addAll(nameLabel, name, hostLabel, host, portLabel, port, button);

        root.getChildren().addAll(vBox);
        return root;
    }
}
