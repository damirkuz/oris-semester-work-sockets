package ru.kuzdikenov.pixelgame.common.model;

public enum ColorExample {
    RED (new MyColor(255, 0, 0)),
    GREEN(new MyColor(0, 128, 0)),
    LIME (new MyColor(0, 255, 0)),
    BLUE (new MyColor(0, 0, 255)),
    AQUA(new MyColor(0, 255, 255)),
    YELLOW(new MyColor(255, 255, 0)),
    WHITE (new MyColor(255, 255, 255)),
    BLACK (new MyColor(0, 0, 0));

    private final MyColor color;

    ColorExample(MyColor color) {
        this.color = color;
    }

    public MyColor getColor() {
        return color;
    }
}
