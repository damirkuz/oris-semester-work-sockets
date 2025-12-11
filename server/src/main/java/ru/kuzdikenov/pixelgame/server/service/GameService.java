package ru.kuzdikenov.pixelgame.server.service;

import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.Canvas;
import ru.kuzdikenov.pixelgame.common.model.Game;
import ru.kuzdikenov.pixelgame.common.model.Room;

import java.util.ArrayList;
import java.util.Map;

public class GameService {

    private final Map<String, Game> activeGames;

    public GameService(Map<String, Game> activeGames) {
        this.activeGames = activeGames;
    }

    public Game startGame(Room room) {
        Canvas canvas = new Canvas(DefaultSettings.CANVAS_WIDTH, DefaultSettings.CANVAS_HEIGHT);
        String gameCode = room.getRoomCode();

        Game game = new Game(gameCode,
                canvas,
                new ArrayList<>(room.getUsers()),
                DefaultSettings.GAME_DURATION);

        activeGames.put(gameCode, game);
        return game;
    }

    public Game getGame(String gameCode) {
        return activeGames.get(gameCode);
    }


}