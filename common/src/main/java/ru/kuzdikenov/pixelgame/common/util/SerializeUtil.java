package ru.kuzdikenov.pixelgame.common.util;

import ru.kuzdikenov.pixelgame.common.dto.PaintPixelUpdateDto;
import ru.kuzdikenov.pixelgame.common.dto.RoomDto;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class SerializeUtil {

    public String packUser(User user) {
        if (user == null) return "";
        return user.id() + DefaultSettings.DELIMITER_LEVEL_0 + user.name();
    }

    public User unpackUser(String value) {
        if (value == null || value.isEmpty()) return null;
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_0), 2);
        String id = parts[0];
        String name = parts.length > 1 ? parts[1] : "";
        return new User(id, name);
    }

    public String packUsers(List<User> users) {
        if (users == null || users.isEmpty()) return "";
        return users.stream()
                .map(this::packUser)
                .collect(Collectors.joining(DefaultSettings.DELIMITER_LEVEL_1));
    }

    public List<User> unpackUsers(String value) {
        if (value == null || value.isEmpty()) return Collections.emptyList();
        return Arrays.stream(value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_1)))
                .map(this::unpackUser)
                .collect(Collectors.toList());
    }


    public String packRoom(RoomDto roomDto) {
        if (roomDto == null) return "";
        String usersPart = packUsers(roomDto.users());
        // roomCode;user1:name;user2:name
        return roomDto.roomCode() + DefaultSettings.DELIMITER_LEVEL_1 + usersPart;
    }

    public RoomDto unpackRoom(String value) {
        if (value == null || value.isEmpty()) return null;
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_1), 2);

        String roomCode = parts[0];
        String usersPart = parts.length > 1 ? parts[1] : "";
        List<User> users = unpackUsers(usersPart);

        return new RoomDto(roomCode, users);
    }

    public String packRooms(List<RoomDto> rooms) {
        if (rooms == null || rooms.isEmpty()) return "";
        return rooms.stream()
                .map(this::packRoom)
                .collect(Collectors.joining(DefaultSettings.DELIMITER_LEVEL_2));
    }

    public List<RoomDto> unpackRooms(String value) {
        if (value == null || value.isEmpty()) return Collections.emptyList();
        return Arrays.stream(value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_2)))
                .map(this::unpackRoom)
                .collect(Collectors.toList());
    }


    public String packGame(Game game) {
        if (game == null) return "";
        return game.gameCode()
                + DefaultSettings.DELIMITER_LEVEL_3
                + packUsers(game.users())
                + DefaultSettings.DELIMITER_LEVEL_3
                + packCanvas(game.getCanvas())
                + DefaultSettings.DELIMITER_LEVEL_3
                + game.duration();
    }

    public Game unpackGame(String value) {
        if (value == null || value.isEmpty()) return null;
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_3));

        if (parts.length < 4) {
            throw new IllegalArgumentException("Invalid game data format: " + value);
        }

        String gameCode = parts[0];
        List<User> users = unpackUsers(parts[1]);
        PixelCanvas pixelCanvas = unpackCanvas(parts[2]);
        int duration = Integer.parseInt(parts[3]);

        return new Game(gameCode, pixelCanvas, users, duration);
    }

    private String packColor(MyColor color) {
        return color.R() + DefaultSettings.DELIMITER_RGB + color.G() + DefaultSettings.DELIMITER_RGB + color.B();
    }

    private MyColor unpackColor(String value) {
        String[] rgb = value.split(DefaultSettings.DELIMITER_RGB);
        return new MyColor(
                Integer.parseInt(rgb[0]),
                Integer.parseInt(rgb[1]),
                Integer.parseInt(rgb[2])
        );
    }


    public String packCanvas(PixelCanvas canvas) {
        if (canvas == null) return "";

        StringBuilder sb = new StringBuilder();
        sb.append(canvas.getWidth()).append(",").append(canvas.getHeight());
        sb.append(DefaultSettings.DELIMITER_CANVAS_HEADER); // "|"

        MyColor[] pixels = canvas.getFlattenedPixels();
        if (pixels.length == 0) return sb.toString();

        MyColor current = pixels[0];
        int count = 1;

        for (int i = 1; i < pixels.length; i++) {
            if (pixels[i].equals(current)) {
                count++;
            } else {
                sb.append(packColor(current))
                        .append(DefaultSettings.DELIMITER_CANVAS_PAIR)
                        .append(count)
                        .append(DefaultSettings.DELIMITER_CANVAS_GROUP);

                current = pixels[i];
                count = 1;
            }
        }

        sb.append(packColor(current))
                .append(DefaultSettings.DELIMITER_CANVAS_PAIR)
                .append(count);

        return sb.toString();
    }

    public PixelCanvas unpackCanvas(String value) {
        if (value == null || value.isEmpty()) return new PixelCanvas(10, 10);

        String[] mainParts = value.split(Pattern.quote(DefaultSettings.DELIMITER_CANVAS_HEADER)); // "|"
        if (mainParts.length < 1) return new PixelCanvas(10, 10);

        String[] dims = mainParts[0].split(",");
        int w = Integer.parseInt(dims[0]);
        int h = Integer.parseInt(dims[1]);

        PixelCanvas canvas = new PixelCanvas(w, h);

        if (mainParts.length < 2 || mainParts[1].isEmpty()) return canvas;

        List<MyColor> colors = new ArrayList<>(w * h);

        String[] groups = mainParts[1].split(Pattern.quote(DefaultSettings.DELIMITER_CANVAS_GROUP)); // ","

        for (String group : groups) {
            String[] pair = group.split(Pattern.quote(DefaultSettings.DELIMITER_CANVAS_PAIR)); // ":"

            MyColor color = unpackColor(pair[0]);
            int count = Integer.parseInt(pair[1]);

            for (int k = 0; k < count; k++) {
                colors.add(color);
            }
        }

        canvas.setFromFlattened(colors.toArray(new MyColor[0]));
        return canvas;
    }

    public String packPaintedPixel(PaintPixelUpdateDto pixelDto) {
        return pixelDto.gameCode() + DefaultSettings.DELIMITER_LEVEL_1 + packPixel(pixelDto.pixel()) + DefaultSettings.DELIMITER_LEVEL_1 + packColor(pixelDto.color());
    }

    public PaintPixelUpdateDto unpackPaintedPixel(String value) {
        if (value == null || value.isEmpty()) return null;
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_1), 3);
        return new PaintPixelUpdateDto(parts[0] , unpackPixel(parts[1]), unpackColor(parts[2]));
    }

    private String packPixel(Pixel pixel) {
        return pixel.x() + DefaultSettings.DELIMITER_LEVEL_0 + pixel.y();
    }

    private Pixel unpackPixel(String value) {
        if (value == null || value.isEmpty()) return null;
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_0), 2);
        return new Pixel(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));

    }

    public String packGameStartConfig(GameStartConfig gameStartConfig) {
        return gameStartConfig.roomCode() + DefaultSettings.DELIMITER_LEVEL_0 + gameStartConfig.duration();
    }

    public GameStartConfig unpackGameStartConfig(String value) {
        if (value == null || value.isEmpty()) return null;
        String[] parts = value.split(Pattern.quote(DefaultSettings.DELIMITER_LEVEL_0), 2);
        return new GameStartConfig(parts[0], Integer.parseInt(parts[1]));
    }
}
