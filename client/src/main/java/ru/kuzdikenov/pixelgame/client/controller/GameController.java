package ru.kuzdikenov.pixelgame.client.controller;


import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import ru.kuzdikenov.pixelgame.client.interactserver.ClientService;
import ru.kuzdikenov.pixelgame.client.render.ColorExamplesRenderer;
import ru.kuzdikenov.pixelgame.client.render.PixelBattleRenderer;
import ru.kuzdikenov.pixelgame.client.view.GameView;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.ColorExample;
import ru.kuzdikenov.pixelgame.common.model.Game;
import ru.kuzdikenov.pixelgame.common.model.MyColor;

import java.util.Arrays;

public class GameController extends BaseController<GameView> {

    private ClientService clientService;
    private String gameCode;
    private Game game;
    private PixelBattleRenderer rendererField;
    private ColorExamplesRenderer colorExamplesRenderer;
    private GraphicsContext gcDown = view.getColorExampleCanvas().getGraphicsContext2D();
    private MyColor nowPaintedColor = ColorExample.BLACK.getColor();

    public GameController(GameView view, ClientService clientService) {
        super(view);
        this.clientService = clientService;
        init();
    }

    @Override
    public void init() {
        view.getExitGameButton().setOnAction(event -> leftGame());
        view.getCanvas().setOnMouseClicked(
                e -> rendererField.handleMouseClick(e.getX(), e.getY(), nowPaintedColor)
        );
        view.getColorExampleCanvas().setOnMouseClicked(
                e -> changeColor(e.getX())
        );
        colorExamplesRenderer = new ColorExamplesRenderer(view.getColorExampleCanvas());
        colorExamplesRenderer.draw();
    }

    private void leftGame() {
        clientService.leftGame(gameCode);
        gameApplication.showMenu();
    }

    private void changeColor(double mouseX) {
        nowPaintedColor = colorExamplesRenderer.handleMouseClick(mouseX, nowPaintedColor);
    }


    public void showGame(Game game) {
        this.gameCode = gameCode;
        this.game = game;
        this.rendererField = new PixelBattleRenderer(view.getCanvas(), game.getCanvas());
        System.out.println(game.getCanvas().getWidth() + " " + game.getCanvas().getHeight());
        rendererField.draw();
        gameApplication.setView(view);
    }

    public void updateGame() {

    }
}
