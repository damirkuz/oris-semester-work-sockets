package ru.kuzdikenov.pixelgame.client.view;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;


public class GameView extends BaseView {

    private final Button exitGameButton = new Button("Выйти из игры");
    private final Canvas canvas = new Canvas(DefaultSettings.CANVAS_WIDTH * DefaultSettings.PIXEL_SIZE, DefaultSettings.CANVAS_HEIGHT * DefaultSettings.PIXEL_SIZE);
    private final Canvas colorExampleCanvas = new Canvas(10 * 4 * DefaultSettings.PIXEL_SIZE, 4 * DefaultSettings.PIXEL_SIZE);

    @Override
    public Parent createView() {
        BorderPane borderPane = new BorderPane();
        borderPane.setTop(exitGameButton);
        borderPane.setCenter(canvas);
        HBox hBox = new HBox(colorExampleCanvas);
        hBox.setAlignment(Pos.CENTER);
        borderPane.setBottom(hBox);

        return borderPane;
    }

    public Button getExitGameButton() {
        return exitGameButton;
    }

    public Canvas getCanvas() {
        return canvas;
    }

    public Canvas getColorExampleCanvas() {
        return colorExampleCanvas;
    }
}
