package ru.kuzdikenov.pixelgame.client.controller;


import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.util.Duration;
import ru.kuzdikenov.pixelgame.client.interactserver.ClientService;
import ru.kuzdikenov.pixelgame.client.render.ColorExamplesRenderer;
import ru.kuzdikenov.pixelgame.client.render.PixelBattleRenderer;
import ru.kuzdikenov.pixelgame.client.util.ImageSaver;
import ru.kuzdikenov.pixelgame.client.view.GameView;
import ru.kuzdikenov.pixelgame.common.model.*;

import java.io.File;

public class GameController extends BaseController<GameView> {

    private final ClientService clientService;
    private String gameCode;
    private PixelBattleRenderer rendererField;
    private ColorExamplesRenderer colorExamplesRenderer;
    private MyColor nowPaintedColor;
    private final BooleanProperty gameFinished;
    private final ImageSaver imageSaver;
    private int timeSeconds;
    private Timeline timeline;

    public GameController(GameView view, ClientService clientService) {
        super(view);
        this.clientService = clientService;
        this.imageSaver = new ImageSaver();
        this.nowPaintedColor = ColorExample.BLACK.getColor();
        this.gameFinished = new SimpleBooleanProperty(false);
        init();
    }

    @Override
    public void init() {
        view.getGameFinishedLabel().visibleProperty().bind(gameFinished);
        view.getGameFinishedLabel().managedProperty().bind(gameFinished);
        view.getExitGameButton().setOnAction(_ -> leftGame());
        view.getDownloadPictureButton().setOnAction(_ -> saveCanvasImage());

        colorExamplesRenderer = new ColorExamplesRenderer(view.getColorExampleCanvas());
        colorExamplesRenderer.draw();
    }

    private void leftGame() {
        clientService.leftGame(gameCode);
        gameApplication.showMenu();
    }

    private void changeColorClicked(double mouseX) {
        nowPaintedColor = colorExamplesRenderer.handleMouseClick(mouseX, nowPaintedColor);
    }

    private void paintPixelClicked(double mouseX, double mouseY) {
        Pixel pixel = rendererField.transformToPixelCoordinates(mouseX, mouseY);
        if (pixel != null) {
            clientService.paintPixel(gameCode, pixel, nowPaintedColor);
        }
    }

    private void saveCanvasImage() {
        File folder = new File("images");
        if (!folder.exists()) {
            folder.mkdirs();
        }

        File file = new File(folder, "canvas" + System.currentTimeMillis() + ".png");
        imageSaver.saveCanvas(view.getCanvas(), file);
    }

    public void showGame(Game game) {
        startTimer(game.duration());
        this.gameCode = game.gameCode();
        gameFinished.setValue(false);

        view.getCanvas().setOnMouseClicked(
                e -> paintPixelClicked(e.getX(), e.getY())
        );
        view.getColorExampleCanvas().setOnMouseClicked(
                e -> changeColorClicked(e.getX())
        );

        updateCanvas(game.getCanvas());
        gameApplication.setView(view);
    }

    public void updateCanvas(PixelCanvas canvas) {
        rendererField = new PixelBattleRenderer(view.getCanvas(), canvas);
        rendererField.draw();
    }

    public void finishGame() {
        view.getCanvas().setOnMouseClicked(_ -> {});
        view.getColorExampleCanvas().setOnMouseClicked(_ -> {});
        gameFinished.setValue(true);
        stopTimer();
    }

    public void startTimer(int duration) {
        this.timeSeconds = duration;

        if (timeline != null) {
            timeline.stop();
        }

        timeline = new Timeline();
        timeline.setCycleCount(Timeline.INDEFINITE);

        timeline.getKeyFrames().add(
                new KeyFrame(Duration.seconds(1), event -> {
                    timeSeconds--;
                    view.getTimerLabel().setText("Осталось секунд: " + timeSeconds);

                    if (timeSeconds <= 0) {
                        stopTimer();
                        finishGame();
                    }
                })
        );

        view.getTimerLabel().setText("Осталось секунд: " + timeSeconds);
        timeline.playFromStart();
    }

    public void stopTimer() {
        view.getTimerLabel().setText("Время вышло!");
        if (timeline != null) {
            timeline.stop();
        }
    }
}
