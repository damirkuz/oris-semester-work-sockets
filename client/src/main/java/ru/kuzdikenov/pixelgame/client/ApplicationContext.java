package ru.kuzdikenov.pixelgame.client;

public abstract class ApplicationContext {

    protected static GameApplication gameApplication;

    public static void setGameApplication(GameApplication app) {
        gameApplication = app;
    }

}
