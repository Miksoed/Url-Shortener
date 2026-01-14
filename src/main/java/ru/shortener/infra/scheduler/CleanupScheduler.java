package ru.shortener.infra.scheduler;

import ru.shortener.config.AppConfig;
import ru.shortener.core.model.ShortLink;
import ru.shortener.infra.repository.LinkRepository;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class CleanupScheduler {

    private final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();

    public CleanupScheduler(LinkRepository repository, AppConfig config) {
        executor.scheduleAtFixedRate(() -> {
            repository.findAll().stream()
                    .filter(ShortLink::isExpired)
                    .forEach(link -> {
                        repository.delete(link.getShortCode());
                        System.out.println("Ссылка удалена по TTL: " + link.getShortCode());
                    });
        }, 0, config.getCleanupIntervalSeconds(), TimeUnit.SECONDS);
    }
}
