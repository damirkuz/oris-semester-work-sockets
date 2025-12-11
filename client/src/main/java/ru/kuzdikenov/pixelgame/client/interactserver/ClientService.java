package ru.kuzdikenov.pixelgame.client.interactserver;

import javafx.application.Platform;
import ru.kuzdikenov.pixelgame.client.controller.GameController;
import ru.kuzdikenov.pixelgame.client.controller.MenuController;
import ru.kuzdikenov.pixelgame.client.controller.RoomController;
import ru.kuzdikenov.pixelgame.common.dto.PaintPixelUpdateDto;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.model.Game;
import ru.kuzdikenov.pixelgame.common.model.MyColor;
import ru.kuzdikenov.pixelgame.common.model.Pixel;
import ru.kuzdikenov.pixelgame.common.model.PixelCanvas;

import java.util.List;

public class ClientService implements ServerListener {

    private final ClientRequest clientRequest;
    private MenuController menuController;
    private RoomController roomController;
    private GameController gameController;

    public ClientService(ClientRequest clientRequest) {
        this.clientRequest = clientRequest;
    }

    public void setMenuController(MenuController menuController) {
        this.menuController = menuController;
    }

    public void setRoomController(RoomController roomController) {
        this.roomController = roomController;
    }

    public void setGameController(GameController gameController) {
        this.gameController = gameController;
    }

    public void getRooms() {
        clientRequest.getRooms();
    }

    public void createRoom() {
        clientRequest.createRoom();
    }

    public void joinRoom(RoomDto roomDto) {
        clientRequest.joinRoom(roomDto.roomCode());
    }

    public void leftRoom(String roomCode) {
        clientRequest.leftRoom(roomCode);
    }

    public void leftGame(String gameCode) {
        clientRequest.leftGame(gameCode);
    }

    public void register(String username) {
        clientRequest.register(username);
    }

    public void startGame(String roomCode) {
        clientRequest.startGame(roomCode);
    }

    public void paintPixel(String gameCode, Pixel pixel, MyColor color) {
        PaintPixelUpdateDto paintPixelUpdateDto = new PaintPixelUpdateDto(gameCode, pixel, color);
        clientRequest.paintPixel(paintPixelUpdateDto);
    }

    public void getRoomInfo(String roomCode) {
        clientRequest.getRoomInfo(roomCode);
    }

    @Override
    public void onRoomsUpdated(List<RoomDto> roomDtos) {
        Platform.runLater(() -> menuController.refreshRooms(roomDtos));
    }

    @Override
    public void userJoinedRoom(String roomCode) {
        Platform.runLater(() -> roomController.showRoom(roomCode));
    }

    @Override
    public void roomInfoReceived(RoomDto roomDto) {
        Platform.runLater(() -> roomController.updateRoomInfo(roomDto));
    }

    @Override
    public void gameStarted(Game game) {
        Platform.runLater(() -> gameController.showGame(game));
    }

    @Override
    public void canvasUpdated(PixelCanvas canvas) {
        Platform.runLater(() -> gameController.updateCanvas(canvas));
    }

    @Override
    public void gameFinished() {
        Platform.runLater(() -> gameController.finishGame());
    }

}
