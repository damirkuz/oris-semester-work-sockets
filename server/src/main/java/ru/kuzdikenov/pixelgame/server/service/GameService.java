package ru.kuzdikenov.pixelgame.server.service;

import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.Canvas;
import ru.kuzdikenov.pixelgame.common.model.Game;
import ru.kuzdikenov.pixelgame.common.model.Room;
import ru.kuzdikenov.pixelgame.common.model.User;
import ru.kuzdikenov.pixelgame.server.interactclient.UserSessionManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class GameService {

    private final Map<String, Game> activeGames;
    private final UserSessionManager userSessionManager;

    public GameService(UserSessionManager userSessionManager) {
        this.userSessionManager = userSessionManager;
        this.activeGames = new ConcurrentHashMap<>();
    }

    public Game startGame(Room room) {
        Canvas canvas = new Canvas(DefaultSettings.CANVAS_WIDTH, DefaultSettings.CANVAS_HEIGHT);
        String gameCode = room.getRoomCode();

        Game game = new Game(gameCode,
                canvas,
                new ArrayList<>(room.getUsers()),
                DefaultSettings.GAME_DURATION);

        activeGames.put(gameCode, game);

        // оповестить пользователей, что они теперь в игре

        return game;
    }

    public void userLeftGame(String gameCode, User user) {
        Game game = getGame(gameCode);
        if (game != null) {
            game.getUsers().remove(user);
        }
    }

    public void hitPixel() {}

    private Game getGame(String gameCode) {
        return activeGames.getOrDefault(gameCode, null);
    }

}