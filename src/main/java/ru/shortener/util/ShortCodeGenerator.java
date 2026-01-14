package ru.shortener.util;

import java.util.Objects;
import java.util.UUID;

public class ShortCodeGenerator {

    private static final String ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final int BASE = ALPHABET.length();

    public static String generate(String url, UUID userId) {
        long hash = Math.abs(Objects.hash(url, userId, System.nanoTime()));
        StringBuilder sb = new StringBuilder();

        while (hash > 0) {
            sb.append(ALPHABET.charAt((int) (hash % BASE)));
            hash /= BASE;
        }
        return sb.toString();
    }
}
