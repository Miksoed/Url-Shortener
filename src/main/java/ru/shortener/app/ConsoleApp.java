package ru.shortener.app;

import ru.shortener.config.AppConfig;
import ru.shortener.core.model.ShortLink;
import ru.shortener.core.model.User;
import ru.shortener.core.service.ShortenerService;

import java.util.Scanner;

public class ConsoleApp {

    public static void main(String[] args) {
        ShortenerService service = AppFactory.create();
        AppConfig config = service.config;

        Scanner scanner = new Scanner(System.in);
        System.out.println("=== URL Shortener CLI ===");

        User user = new User();
        System.out.println("Ваш UUID: " + user.getUuid());
        System.out.println("Введите команды: help для списка");

        boolean running = true;
        while (running) {
            System.out.print("> ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split(" ");
            String cmd = parts[0].toLowerCase();

            try {
                switch (cmd) {
                    case "help" -> printHelp();
                    case "exit" -> {
                        running = false;
                        System.out.println("Выход...");
                    }
                    case "create" -> {
                        if (parts.length < 3) {
                            System.out.println("Использование: create <url> <лимит>");
                            break;
                        }
                        String url = parts[1];
                        int limit = Integer.parseInt(parts[2]);
                        ShortLink link = service.create(url, limit, user);
                        System.out.println("Короткая ссылка: " + config.getDomain() + "/" + link.getShortCode());
                        System.out.println("Срок жизни (час): " + config.getTtlHours());
                        System.out.println("Лимит переходов: " + limit);
                    }
                    case "goto" -> {
                        if (parts.length < 2) {
                            System.out.println("Использование: goto <shortCode>");
                            break;
                        }
                        String code = parts[1];
                        service.redirect(code);
                        System.out.println("Перешли на исходный URL");
                    }
                    default -> System.out.println("Неизвестная команда. help для списка.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static void printHelp() {
        System.out.println("Список команд:");
        System.out.println(" help                   - показать справку");
        System.out.println(" create <url> <лимит>   - создать короткую ссылку");
        System.out.println(" goto <shortCode>       - перейти по короткой ссылке");
        System.out.println(" exit                   - выйти из приложения");
    }
}
