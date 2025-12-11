package ru.kuzdikenov.pixelgame.server.service;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TimerService {

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    private final Map<String, ScheduledFuture<?>> activeTimers = new ConcurrentHashMap<>();

    public void startTimer(String gameCode, int durationSeconds, Runnable onFinishAction) {


        ScheduledFuture<?> future = scheduler.schedule(() -> {
            try {
                onFinishAction.run();
            } finally {
                activeTimers.remove(gameCode);
            }
        }, durationSeconds, TimeUnit.SECONDS);

        activeTimers.put(gameCode, future);
    }


    public void cancelTimer(String gameId) {
        ScheduledFuture<?> future = activeTimers.remove(gameId);
        if (future != null) {
            future.cancel(false);
        }
    }


    public void shutdown() {
        scheduler.shutdown();
    }
}
