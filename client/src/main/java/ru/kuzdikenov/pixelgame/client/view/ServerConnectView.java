package ru.kuzdikenov.pixelgame.client.view;

import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;


public class ServerConnectView extends BaseView {

    private final Label nameLabel = new Label("Имя:");
    private final Label hostLabel = new Label("Хост:");
    private final Label portLabel = new Label("Порт:");
    private final TextField name = new TextField();
    private final TextField host = new TextField();
    private final TextField port = new TextField();
    private final Label errorLabel = new Label("Ошибка подключения :(");

    private final Button connectButton = new Button("Подключиться");

    @Override
    public Parent createView() {
        VBox vBox = new VBox(5);
        vBox.getChildren().addAll(nameLabel, name, hostLabel, host, portLabel, port, connectButton, errorLabel);
        return new AnchorPane(vBox);
    }

    public Label getNameLabel() {
        return nameLabel;
    }

    public Label getHostLabel() {
        return hostLabel;
    }

    public Label getPortLabel() {
        return portLabel;
    }

    public TextField getName() {
        return name;
    }

    public TextField getHost() {
        return host;
    }

    public TextField getPort() {
        return port;
    }

    public Button getConnectButton() {
        return connectButton;
    }

    public Label getErrorLabel() {
        return errorLabel;
    }
}
