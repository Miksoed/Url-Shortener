package ru.shortener.core.model;

import java.time.Instant;
import java.util.UUID;

public class ShortLink {

    private final String shortCode;
    private final String originalUrl;
    private final UUID ownerId;
    private final Instant expiresAt;
    private final int maxClicks;
    private int clicks;

    public ShortLink(String shortCode, String originalUrl, UUID ownerId, Instant expiresAt, int maxClicks) {
        this.shortCode = shortCode;
        this.originalUrl = originalUrl;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
        this.maxClicks = maxClicks;
        this.clicks = 0;
    }

    public String getShortCode() { return shortCode; }
    public String getOriginalUrl() { return originalUrl; }
    public UUID getOwnerId() { return ownerId; }
    public Instant getExpiresAt() { return expiresAt; }
    public int getMaxClicks() { return maxClicks; }
    public int getClicks() { return clicks; }

    public boolean isExpired() { return Instant.now().isAfter(expiresAt); }
    public boolean canRedirect() { return clicks < maxClicks; }
    public void registerClick() {
        if (!canRedirect()) throw new IllegalStateException("Лимит кликов превышен");
        clicks++;
    }
}
