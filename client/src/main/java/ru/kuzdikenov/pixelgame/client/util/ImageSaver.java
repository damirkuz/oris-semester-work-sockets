package ru.kuzdikenov.pixelgame.client.util;


import javafx.embed.swing.SwingFXUtils;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.WritableImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.awt.image.RenderedImage;

public class ImageSaver {

    public void saveCanvas(Canvas canvas, File file) {
        try {
            WritableImage writableImage = new WritableImage(
                    (int) canvas.getWidth(),
                    (int) canvas.getHeight()
            );


            canvas.snapshot(null, writableImage);


            RenderedImage renderedImage = SwingFXUtils.fromFXImage(writableImage, null);


            ImageIO.write(renderedImage, "png", file);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
