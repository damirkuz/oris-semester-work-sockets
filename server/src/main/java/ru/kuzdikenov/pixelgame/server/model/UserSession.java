package ru.kuzdikenov.pixelgame.server.model;

import ru.kuzdikenov.pixelgame.common.model.User;
import ru.kuzdikenov.pixelgame.server.PixelBattleServer;

public record UserSession(
        User user,
        PixelBattleServer.Client client
) {

}
