package ru.kuzdikenov.pixelgame.common.util;

import java.util.Random;
import java.util.UUID;

public record RandomGenerator(Random random) {

    public String generateRoomCode() {
        StringBuilder sb = new StringBuilder();
        int ROOM_CODE_LENGTH = 5;
        for (int i = 0; i < ROOM_CODE_LENGTH; i++) {
            int ASCII_LETTER_A = 'A';
            int ASCII_LETTER_Z = 'Z';
            sb.append((char) random.nextInt(ASCII_LETTER_A, ASCII_LETTER_Z + 1));
        }
        return sb.toString();
    }

    public String generateUserId() {
        return UUID.randomUUID().toString();
    }
}
