package ru.kuzdikenov.pixelgame.common.model;

public class Canvas {
    private int width;
    private int height;
    private Color[][] field;

    public Canvas(int width, int height) {
        this.width = width;
        this.height = height;
        this.field = new Color[height][width];
        fillAllField(ColorExample.WHITE.getColor());
    }

    public void hit(Point point, Color color) {
        int row = point.y();
        int col = point.x();

        // возможно придётся что-то делать из-за многопоточности
        field[row][col] = color;
    }

    private void fillAllField(Color color) {
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                field[i][j] = color;
            }
        }
    }

}
