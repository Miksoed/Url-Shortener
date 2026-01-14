package ru.shortener.core.service;

import ru.shortener.config.AppConfig;
import ru.shortener.core.exception.*;
import ru.shortener.core.model.*;
import ru.shortener.infra.repository.LinkRepository;
import ru.shortener.util.ShortCodeGenerator;

import java.awt.Desktop;
import java.net.URI;
import java.net.URISyntaxException;

public class ShortenerService {

    public final LinkRepository repository;
    public final AppConfig config;

    public ShortenerService(LinkRepository repository, AppConfig config) {
        this.repository = repository;
        this.config = config;
    }

    public ShortLink create(String url, int limit, User user) {
        validateUrl(url);
        String code = ShortCodeGenerator.generate(url, user.getUuid());
        var expiresAt = java.time.Instant.now().plus(java.time.Duration.ofHours(config.getTtlHours()));
        ShortLink link = new ShortLink(code, url, user.getUuid(), expiresAt, limit);
        repository.save(link);
        return link;
    }

    public void redirect(String code) throws Exception {
        ShortLink link = repository.find(code).orElseThrow(() -> new IllegalStateException("Ссылка не найдена: " + code));

        if (link.isExpired()) {
            repository.delete(code);
            throw new LinkExpiredException(code);
        }

        if (!link.canRedirect()) {
            throw new LimitExceededException(code);
        }

        link.registerClick();

        if (Desktop.isDesktopSupported()) {
            Desktop.getDesktop().browse(new URI(link.getOriginalUrl()));
        } else {
            throw new UnsupportedOperationException("Desktop недоступен для открытия URL");
        }
    }

    private void validateUrl(String url) {
        if (url == null || url.isBlank()) throw new IllegalArgumentException("URL не может быть пустым");
        try { new URI(url); } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Неверный формат URL: " + url, e);
        }
    }

    public void checkOwnership(ShortLink link, User user) {
        if (!link.getOwnerId().equals(user.getUuid())) {
            throw new AccessDeniedException(user.getUuid());
        }
    }
}
