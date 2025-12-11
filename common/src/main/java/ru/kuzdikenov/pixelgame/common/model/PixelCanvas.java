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

    public void hit(Point point, MyColor color) {
        int row = point.y();
        int col = point.x();


        field[row][col] = color;
    }

    private void fillAllField(MyColor color) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                field[i][j] = color;
            }
        }
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public synchronized void setPixel(int x, int y, MyColor color) {
        if (isValid(x, y)) {
            field[y][x] = color;
        }
    }

    public synchronized MyColor getPixel(int x, int y) {
        return isValid(x, y) ? field[y][x] : ColorExample.WHITE.getColor();
    }

    public synchronized MyColor[][] getSnapshot() {
        MyColor[][] copy = new MyColor[height][width];
        for (int i = 0; i < height; i++) {
            System.arraycopy(field[i], 0, copy[i], 0, width);
        }
        return copy;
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
