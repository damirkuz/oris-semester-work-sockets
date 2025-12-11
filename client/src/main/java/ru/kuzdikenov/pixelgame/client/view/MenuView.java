package ru.kuzdikenov.pixelgame.client.view;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.*;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;

import java.util.function.Consumer;


public class MenuView extends BaseView {

    private final ObservableList<RoomDto> rooms = FXCollections.observableArrayList();

    private final ListView<RoomDto> listView = new ListView<>(rooms);
    private final Button createRoomButton = new Button("Создать комнату");
    private final Button refreshRoomsButton = new Button("Обновить");

    private Consumer<RoomDto> enterRoomHandler;

    public Parent createView() {
        listView.setCellFactory(lv -> new ListCell<RoomDto>() {
            @Override
            protected void updateItem(RoomDto room, boolean empty) {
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

    private HBox processRoom(RoomDto room) {
        Label roomCode = new Label(room.roomCode());
        Label online = new Label("Онлайн: " + room.users().size());
        Button enter = new Button("Войти");
        enter.setOnAction(event -> enterRoomHandler.accept(room));
        return new HBox(5, roomCode, online, enter);
    }

    public ObservableList<RoomDto> getRooms() {
        return rooms;
    }

    public ListView<RoomDto> getListView() {
        return listView;
    }

    public Button getCreateRoomButton() {
        return createRoomButton;
    }

    public void setEnterRoomHandler(Consumer<RoomDto> enterRoomHandler) {
        this.enterRoomHandler = enterRoomHandler;
    }

    public Button getRefreshRoomsButton() {
        return refreshRoomsButton;
    }
}

