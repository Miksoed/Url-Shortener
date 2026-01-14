package ru.shortener.config;

import java.io.InputStream;
import java.util.Properties;

public final class PropertiesLoader {

    private static final String CONFIG_FILE = "application.properties";

    private PropertiesLoader() {}

    public static AppConfig load() {
        Properties props = new Properties();
        try (InputStream is = PropertiesLoader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (is == null) throw new IllegalStateException("application.properties не найден");
            props.load(is);

            String domain = props.getProperty("app.domain");
            long ttl = Long.parseLong(props.getProperty("app.default.ttl.hours"));
            long cleanup = Long.parseLong(props.getProperty("app.cleanup.interval.seconds"));

            return new AppConfig(domain, ttl, cleanup);

        } catch (Exception e) {
            throw new IllegalStateException("Ошибка загрузки конфигурации", e);
        }
    }
}
