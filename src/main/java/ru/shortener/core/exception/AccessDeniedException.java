package ru.shortener.core.exception;

import java.util.UUID;

public class AccessDeniedException extends RuntimeException {
    public AccessDeniedException(UUID userId) {
        super("Доступ запрещён для пользователя: " + userId);
    }
}
