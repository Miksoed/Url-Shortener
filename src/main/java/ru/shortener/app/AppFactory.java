package ru.shortener.app;

import ru.shortener.config.AppConfig;
import ru.shortener.config.PropertiesLoader;
import ru.shortener.core.service.ShortenerService;
import ru.shortener.infra.repository.LinkRepository;
import ru.shortener.infra.scheduler.CleanupScheduler;

public final class AppFactory {

    private AppFactory() {}

    public static ShortenerService create() {
        AppConfig config = PropertiesLoader.load();
        LinkRepository repository = new LinkRepository();
        new CleanupScheduler(repository, config);
        return new ShortenerService(repository, config);
    }
}
