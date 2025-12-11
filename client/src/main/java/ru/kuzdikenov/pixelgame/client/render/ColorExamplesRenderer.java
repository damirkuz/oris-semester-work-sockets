package ru.kuzdikenov.pixelgame.client.render;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import ru.kuzdikenov.pixelgame.common.model.ColorExample;
import ru.kuzdikenov.pixelgame.common.model.MyColor;

import java.util.Arrays;
import java.util.List;

public class ColorExamplesRenderer extends BaseRenderer {

    private final int gap = 2 * pixelSize;
    private final int itemSize = 3 * pixelSize;
    private final int step = gap + itemSize;

    public ColorExamplesRenderer(Canvas fxCanvas) {
        super(fxCanvas);
    }

    private final List<MyColor> colors = Arrays.stream(ColorExample.values()).map(ColorExample::getColor).toList();

    @Override
    public void draw() {
        double width = fxCanvas.getWidth();
        double height = fxCanvas.getHeight();
        gc.clearRect(0, 0, width, height);

        int current = 0;
        for (MyColor color: colors) {
            gc.setFill(mapColor(color));
            gc.fillRect(current, 0, itemSize, itemSize);
            current += step;
        }
    }

    public MyColor handleMouseClick(double mouseX, MyColor nowColor) {
        int index = (int) (mouseX / step);
        double positionInStep = mouseX % step;

        if (positionInStep < itemSize && index < colors.size()) {
            return colors.get(index);
        }
        return nowColor;
    }
}
