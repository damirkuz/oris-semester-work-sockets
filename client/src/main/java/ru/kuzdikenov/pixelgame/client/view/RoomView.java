package ru.kuzdikenov.pixelgame.client.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;



public class RoomView extends BaseView {

    private final Label roomCode = new Label("Код комнаты: ?????");
    private final ObservableList<String> users = FXCollections.observableArrayList();
    private final ListView<String> usersInRoom = new ListView<>(users);
    private final Button backToMenuButton = new Button("Вернуться в меню");
    private final Button startGameButton = new Button("Начать игру");
    private final Label gameDurationLabel = new Label("Длительность игры в секундах");
    private final TextField gameDuration = new TextField();


    @Override
    public Parent createView() {
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(roomCode);
        borderPane.setLeft(usersInRoom);
        VBox vBox = new VBox(5);
        vBox.getChildren().addAll(backToMenuButton, gameDurationLabel, gameDuration,  startGameButton);
        borderPane.setRight(vBox);

        return new AnchorPane(borderPane);
    }

    public Label getRoomCode() {
        return roomCode;
    }


    public ObservableList<String> getUsers() {
        return users;
    }

    public Button getBackToMenuButton() {
        return backToMenuButton;
    }

    public Button getStartGameButton() {
        return startGameButton;
    }

    public TextField getGameDuration() {
        return gameDuration;
    }
}
