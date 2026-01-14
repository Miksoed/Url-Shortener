package ru.shortener.core.exception;

public class LinkExpiredException extends RuntimeException {
    public LinkExpiredException(String shortCode) {
        super("Срок действия ссылки истёк: " + shortCode);
    }
}
