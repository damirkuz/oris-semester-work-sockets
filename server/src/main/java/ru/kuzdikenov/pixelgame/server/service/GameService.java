package ru.kuzdikenov.pixelgame.server.service;

import ru.kuzdikenov.pixelgame.common.dto.PaintPixelUpdateDto;
import ru.kuzdikenov.pixelgame.common.interaction.DefaultSettings;
import ru.kuzdikenov.pixelgame.common.model.*;
import ru.kuzdikenov.pixelgame.server.interactclient.ServerRequest;
import ru.kuzdikenov.pixelgame.server.interactclient.UserSessionManager;
import ru.kuzdikenov.pixelgame.server.model.UserSession;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class GameService {

    private final Map<String, Game> activeGames;
    private final UserSessionManager userSessionManager;
    private final TimerService timerService;
    private final ServerRequest serverRequest;

    public GameService(UserSessionManager userSessionManager, TimerService timerService, ServerRequest serverRequest) {
        this.userSessionManager = userSessionManager;
        this.timerService = timerService;
        this.serverRequest = serverRequest;
        this.activeGames = new ConcurrentHashMap<>();
    }

    public Game startGame(Room room, GameStartConfig gameStartConfig) {
        PixelCanvas pixelCanvas = new PixelCanvas(DefaultSettings.CANVAS_WIDTH, DefaultSettings.CANVAS_HEIGHT);
        String gameCode = gameStartConfig.roomCode();
        int duration = gameStartConfig.duration();

        if (duration <= 0) {
            duration = DefaultSettings.GAME_DURATION;
        }

        Game game = new Game(gameCode,
                pixelCanvas,
                new ArrayList<>(room.getUsers()),
                duration);

        activeGames.put(gameCode, game);

        timerService.startTimer(gameCode, game.duration(), () -> finishGame(gameCode));

        return game;
    }

    public void userLeftGame(String gameCode, User user) {
        Game game = getGame(gameCode);
        if (game != null) {
            game.users().remove(user);
        }
    }

    public PixelCanvas paintPixel(PaintPixelUpdateDto pixelDto) {
        Game game = getGame(pixelDto.gameCode());
        if (game != null) {
            game.getCanvas().setPixel(pixelDto.pixel(), pixelDto.color());
            return game.getCanvas().getSnapshot();
        }
        return null;
    }

    public Game getGame(String gameCode) {
        return activeGames.getOrDefault(gameCode, null);
    }

    private void finishGame(String gameCode) {
        Game game = getGame(gameCode);
        activeGames.remove(gameCode);
        for (User user: game.users()) {
            UserSession session = userSessionManager.getSession(user.id());
            serverRequest.sendGameFinish(session.client());
        }
    }

}