package ru.kuzdikenov.pixelgame.client.render;

import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;
import ru.kuzdikenov.pixelgame.common.model.MyColor;
import ru.kuzdikenov.pixelgame.common.model.PixelCanvas;
import ru.kuzdikenov.pixelgame.common.model.Pixel;

public class PixelBattleRenderer extends BaseRenderer {

    private final PixelCanvas pixelCanvas;

    public PixelBattleRenderer(Canvas fxCanvas, PixelCanvas pixelCanvas) {
        super(fxCanvas);
        this.pixelCanvas = pixelCanvas;
    }

    public void draw() {

        gc.clearRect(0, 0, fxCanvas.getWidth(), fxCanvas.getHeight());

        MyColor[][] pixels = pixelCanvas.getField();

        int width = pixelCanvas.getWidth();
        int height = pixelCanvas.getHeight();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {

                MyColor color = pixels[y][x];

                gc.setFill(Color.rgb(color.R(), color.G(), color.B()));

                gc.fillRect(x * pixelSize, y * pixelSize, pixelSize, pixelSize);

                gc.setStroke(Color.GRAY);
                gc.strokeRect(x * pixelSize, y * pixelSize, pixelSize, pixelSize);
            }
        }
    }



    public Pixel transformToPixelCoordinates(double mouseX, double mouseY) {
        int gridX = (int) (mouseX / pixelSize);
        int gridY = (int) (mouseY / pixelSize);

        if (gridX >= 0 && gridX < pixelCanvas.getWidth() &&
                gridY >= 0 && gridY < pixelCanvas.getHeight()) {
            return new Pixel(gridX, gridY);
        }
        return null;
    }
}

