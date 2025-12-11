package ru.kuzdikenov.pixelgame.common.util;

import java.util.Random;
import java.util.UUID;

public class RandomGenerator {

    private final Random random;
    private final int ROOM_CODE_LENGTH = 5;
    private final int ASCII_LETTER_A = (int) 'A';
    private final int ASCII_LETTER_Z = (int) 'Z';

    public RandomGenerator(Random random) {
        this.random = random;
    }

    public String generateRoomCode() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ROOM_CODE_LENGTH; i++) {
            sb.append((char) random.nextInt(ASCII_LETTER_A, ASCII_LETTER_Z + 1));
        }
        return sb.toString();
    }

    public String generateUserId() {
        return UUID.randomUUID().toString();
    }
}
