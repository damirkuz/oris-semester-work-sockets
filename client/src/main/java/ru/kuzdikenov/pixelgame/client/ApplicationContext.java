package ru.kuzdikenov.pixelgame.client;

public abstract class ApplicationContext {

    protected static GameApplication gameApplication;

    public GameApplication getGameApplication() {
        if (gameApplication == null) {
            throw new IllegalStateException("GameApplication has not been initialized");
        }
        return gameApplication;
    }

    public static void setGameApplication(GameApplication app) {
        gameApplication = app;
    }

}
