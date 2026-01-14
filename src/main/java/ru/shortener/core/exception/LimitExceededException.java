package ru.shortener.core.exception;

public class LimitExceededException extends RuntimeException {
    public LimitExceededException(String shortCode) {
        super("Лимит переходов исчерпан для ссылки: " + shortCode);
    }
}
