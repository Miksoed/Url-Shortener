package ru.shortener.config;

public class AppConfig {

    private final String domain;
    private final long ttlHours;
    private final long cleanupIntervalSeconds;

    public AppConfig(String domain, long ttlHours, long cleanupIntervalSeconds) {
        this.domain = domain;
        this.ttlHours = ttlHours;
        this.cleanupIntervalSeconds = cleanupIntervalSeconds;
    }

    public String getDomain() { return domain; }
    public long getTtlHours() { return ttlHours; }
    public long getCleanupIntervalSeconds() { return cleanupIntervalSeconds; }
}
