package ru.kuzdikenov.pixelgame.common.dto;

import ru.kuzdikenov.pixelgame.common.model.MyColor;
import ru.kuzdikenov.pixelgame.common.model.Pixel;

public record PaintPixelUpdateDto(
        String gameCode,
        Pixel pixel,
        MyColor color
) {
}
