package ru.kuzdikenov.pixelgame.client.render;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.MyColor;

public abstract class BaseRenderer {

    protected final Canvas fxCanvas;
    protected final int pixelSize = DefaultSettings.PIXEL_SIZE;
    protected final GraphicsContext gc;

    protected BaseRenderer(Canvas fxCanvas) {
        this.fxCanvas = fxCanvas;
        gc = fxCanvas.getGraphicsContext2D();
    }

    protected Color mapColor(MyColor myColor) {
        return Color.rgb(myColor.R(), myColor.G(), myColor.B());
    }

    public abstract void draw();

    public GraphicsContext getGraphicsContext() {
        return gc;
    }
}
