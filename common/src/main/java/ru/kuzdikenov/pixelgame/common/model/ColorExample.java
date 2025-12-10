package ru.kuzdikenov.pixelgame.common.model;

public enum ColorExample {
    RED (new Color(255, 0, 0)),
    GREEN (new Color(0, 255, 0)),
    BLUE (new Color(0, 0, 255)),
    WHITE (new Color(255, 255, 255)),
    BLACK (new Color(0, 0, 0));

    private Color color;

    ColorExample(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}
