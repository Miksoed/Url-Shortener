# URL Shortener (Java)

Локальный сервис для сокращения ссылок с поддержкой лимита переходов и времени жизни (TTL).  
Проект реализован на Java, управляется через консоль.

## Особенности проекта

1. Создание коротких ссылок для каждого пользователя (UUID)
2. Лимит переходов по ссылке 
3. Время жизни ссылки (TTL) и автоматическое удаление 
4. Уведомления пользователя при истечении TTL или лимита переходов 
5. Редирект на оригинальный URL через CLI 
6. Полностью локальный сервис без подключения к внешним сайтам

## Структура проекта

```

src/main/java/ru/shortener/
├── app
│   ├── AppFactory.java
│   └── ConsoleApp.java
├── config
│   ├── AppConfig.java
│   └── PropertiesLoader.java
├── core
│   ├── exception
│   │   ├── AccessDeniedException.java
│   │   ├── LimitExceededException.java
│   │   └── LinkExpiredException.java
│   └── model
│       ├── ShortLink.java
│       └── User.java
│   └── service
│       └── ShortenerService.java
├── infra
│   ├── repository
│   │   └── LinkRepository.java
│   └── scheduler
│       └── CleanupScheduler.java
└── util
└── ShortCodeGenerator.java

````

---

## Конфигурация

Файл `src/main/resources/application.properties`:

```properties
app.domain=clck.ru
app.default.ttl.hours=24
app.cleanup.interval.seconds=60
````

* `app.domain` — домен для отображения короткой ссылки (символический)
* `app.default.ttl.hours` — время жизни ссылки в часах
* `app.cleanup.interval.seconds` — интервал проверки протухших ссылок

---

## 🚀 Запуск проекта

1. Открой проект в IntelliJ IDEA.
2. `Build → Rebuild Project`.
3. Запусти `ConsoleApp.java`.
4. Используй команды:

```text
help                   - показать справку
create <url> <лимит>   - создать короткую ссылку
goto <shortCode>       - перейти по короткой ссылке
exit                   - выйти
```

### Пример работы

```
> create https://example.com 5
Короткая ссылка: clck.ru/Ab12X
Срок жизни (час): 24
Лимит переходов: 5

> goto Ab12X
Перешли на исходный URL
```

> ⚠️ Для работы редиректа обязательно запускать через CLI, ссылки напрямую в браузере на `clck.ru` не работают.

---

## 🧪 Тестирование

* Создание ссылок для разных пользователей → уникальные коды
* Проверка лимита переходов → блокировка после достижения лимита
* Проверка TTL → автоматическое удаление ссылки через `CleanupScheduler`
* Проверка редиректа через CLI → `goto <shortCode>`

---

## 🛠 Архитектура

* **core** — бизнес-логика, модели, сервисы
* **infra** — репозитории и планировщики
* **util** — вспомогательные функции, генерация кодов
* **app** — CLI и фабрика создания сервисов
* **config** — конфигурация и загрузка настроек

---

## 📌 Примечания

* Сервис локальный, все данные хранятся в памяти.
* Для работы в веб нужно реализовать серверную часть (Spring Boot/Servlet) и подключить реальный домен.