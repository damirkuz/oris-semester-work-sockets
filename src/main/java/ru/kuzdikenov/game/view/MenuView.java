package ru.kuzdikenov.game.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.*;
import ru.kuzdikenov.game.model.Room;


public class MenuView extends BaseView {

    private final ObservableList<Room> rooms = FXCollections.observableArrayList();

    private final ListView<Room> listView = new ListView<>(rooms);
    private final Button createRoomButton = new Button("Создать комнату");
    private final Button refreshRoomsButton = new Button("Обновить комнаты");

    public Parent createView() {
        listView.setCellFactory(lv -> new ListCell<Room>() {
            @Override
            protected void updateItem(Room room, boolean empty) {
                super.updateItem(room, empty);
                if (empty || room == null) {
                    setGraphic(null);
                } else {
                    setGraphic(processRoom(room));
                }
            }
        });


        VBox vBox = new VBox(5, listView, refreshRoomsButton, createRoomButton);
        return new AnchorPane(vBox);
    }

    private HBox processRoom(Room room) {
        Label roomCode = new Label(room.getRoomCode());
        Button enter = new Button("Войти");
        return new HBox(5, roomCode, enter);
    }

    public ObservableList<Room> getRooms() {
        return rooms;
    }

    public ListView<Room> getListView() {
        return listView;
    }

    public Button getCreateRoomButton() {
        return createRoomButton;
    }

    public Button getRefreshRoomsButton() {
        return refreshRoomsButton;
    }
}

