package ru.kuzdikenov.pixelgame.common.model;

public class PixelCanvas {
    private int width;
    private int height;
    private MyColor[][] field;

    public PixelCanvas(int width, int height) {
        this.width = width;
        this.height = height;
        this.field = new MyColor[height][width];
        fillAllField(ColorExample.WHITE.getColor());
    }

    private PixelCanvas(int width, int height, MyColor[][] field) {
        this.width = width;
        this.height = height;
        this.field = field;
    }

    public void hit(Pixel pixel, MyColor color) {
        int row = pixel.y();
        int col = pixel.x();


        field[row][col] = color;
    }

    private void fillAllField(MyColor color) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                field[i][j] = color;
            }
        }
    }

    private boolean isValid(Pixel pixel) {
        return pixel.x() >= 0 && pixel.x() < width && pixel.y() >= 0 && pixel.y() < height;
    }

    public synchronized void setPixel(Pixel pixel, MyColor color) {
        if (isValid(pixel)) {
            field[pixel.y()][pixel.x()] = color;
        }
    }

//    public synchronized MyColor getPixel(int x, int y) {
//        return isValid(x, y) ? field[y][x] : ColorExample.WHITE.getColor();
//    }


    public synchronized PixelCanvas getSnapshot() {
        MyColor[][] copy = new MyColor[height][width];
        for (int i = 0; i < height; i++) {
            System.arraycopy(field[i], 0, copy[i], 0, width);
        }
        return new PixelCanvas(width, height, copy);
    }

    public synchronized MyColor[] getFlattenedPixels() {
        MyColor[] flat = new MyColor[width * height];
        int idx = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                flat[idx++] = field[y][x];
            }
        }
        return flat;
    }

    public synchronized void setFromFlattened(MyColor[] colors) {
        if (colors.length != width * height) return;
        int idx = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                field[y][x] = colors[idx++];
            }
        }
    }

    public MyColor[][] getField() {
        return field;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}
