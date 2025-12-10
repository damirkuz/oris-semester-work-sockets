package ru.kuzdikenov.pixelgame.client.controller;

import ru.kuzdikenov.pixelgame.client.ApplicationContext;
import ru.kuzdikenov.pixelgame.client.view.BaseView;

public abstract class BaseController<V extends BaseView> extends ApplicationContext {

    protected final V view;

    public BaseController(V view) {
        this.view = view;
    }

    public abstract void init();
}
