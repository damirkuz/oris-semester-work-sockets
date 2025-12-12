package ru.kuzdikenov.pixelgame.client.controller;


import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import ru.kuzdikenov.pixelgame.client.interactserver.ClientService;
import ru.kuzdikenov.pixelgame.client.render.ColorExamplesRenderer;
import ru.kuzdikenov.pixelgame.client.render.PixelBattleRenderer;
import ru.kuzdikenov.pixelgame.client.view.GameView;
import ru.kuzdikenov.pixelgame.common.model.*;

public class GameController extends BaseController<GameView> {

    private final ClientService clientService;
    private String gameCode;
    private PixelBattleRenderer rendererField;
    private ColorExamplesRenderer colorExamplesRenderer;
    private MyColor nowPaintedColor;
    private final BooleanProperty gameFinished;

    public GameController(GameView view, ClientService clientService) {
        super(view);
        this.clientService = clientService;
        this.nowPaintedColor = ColorExample.BLACK.getColor();
        this.gameFinished = new SimpleBooleanProperty(false);
        init();
    }

    @Override
    public void init() {
        view.getGameFinishedLabel().visibleProperty().bind(gameFinished);
        view.getGameFinishedLabel().managedProperty().bind(gameFinished);
        view.getExitGameButton().setOnAction(_ -> leftGame());
        view.getCanvas().setOnMouseClicked(
                e -> paintPixelClicked(e.getX(), e.getY())
        );
        view.getColorExampleCanvas().setOnMouseClicked(
                e -> changeColorClicked(e.getX())
        );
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


    public void showGame(Game game) {
        this.gameCode = game.gameCode();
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
    }
}
