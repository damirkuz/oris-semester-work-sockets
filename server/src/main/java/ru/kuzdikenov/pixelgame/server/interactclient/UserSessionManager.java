package ru.kuzdikenov.pixelgame.server.interactclient;

import ru.kuzdikenov.pixelgame.common.model.User;
import ru.kuzdikenov.pixelgame.server.PixelBattleServer;
import ru.kuzdikenov.pixelgame.server.model.UserSession;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserSessionManager {
    private final Map<String, UserSession> sessions = new ConcurrentHashMap<>();

    public void createSession(User user, PixelBattleServer.Client client) {
        UserSession userSession = new UserSession(user, client);
        sessions.put(user.id(), userSession);
    }

    public UserSession getSession(String userId) {
        return sessions.get(userId);
    }
}
