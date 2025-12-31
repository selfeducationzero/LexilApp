# LexilApp Backend

Бэкенд для приложения LexilApp - системы интервального повторения для изучения языков с использованием ИИ-чата.

## Технологии

- Java 17
- Spring Boot 3.4.1
- Spring Data JPA
- SQLite база данных
- Swagger/OpenAPI для документации API
- Maven для сборки

## Архитектура

Проект следует стандартной архитектуре Spring Boot с разделением на слои:

- **Entity**: Модели данных (User, Level, Word, Chat, Message)
- **Repository**: Репозитории для работы с БД
- **Service**: Бизнес-логика
- **Controller**: REST API эндпоинты

## Функциональность

### Уровни (Levels)
- CRUD операции для уровней обучения

### Слова (Words)
- Управление словарным запасом с интервальным повторением
- Алгоритм spaced repetition (по типу Anki)
- Создание, обновление и удаление слов
- Повторение слов с оценкой качества ответа

## Запуск

### Предварительные требования

- Java 17 или выше
- Maven 3.6+

### Установка и запуск

1. Клонируйте репозиторий:
```bash
git clone https://github.com/ErnandesDaniel/LexilApp.git
cd LexilApp/backend
```

2. Соберите проект:
```bash
mvn clean compile
```

3. Запустите приложение:
```bash
mvn spring-boot:run
```

Приложение запустится на порту 8080.

### База данных

SQLite база данных `lexilapp.db` будет автоматически создана в папке `backend` при первом запуске.

## API Документация

После запуска приложения откройте Swagger UI для просмотра и тестирования API:

http://localhost:8080/swagger-ui.html

## Основные эндпоинты

### Уровни (Levels)
- `GET /api/levels` - Получить все уровни
- `GET /api/levels/{id}` - Получить уровень по ID
- `POST /api/levels` - Создать уровень
- `PUT /api/levels/{id}` - Обновить уровень
- `DELETE /api/levels/{id}` - Удалить уровень

### Слова (Words)
- `GET /api/words` - Получить все слова
- `GET /api/words/level/{levelId}` - Получить слова уровня
- `GET /api/words/due` - Получить слова для повторения
- `GET /api/words/{id}` - Получить слово по ID
- `POST /api/words` - Создать слово
- `PUT /api/words/{id}` - Обновить слово
- `PUT /api/words/{id}/review?quality={0-5}` - Обновить слово после повторения
- `DELETE /api/words/{id}` - Удалить слово

## Интервальное повторение

Алгоритм основан на SuperMemo SM-2:

- Качество ответа: 0-5 (0=полное забывание, 5=идеальный ответ)
- Интервал повторения увеличивается в зависимости от качества
- Коэффициент легкости корректируется для оптимизации расписания

## Разработка

### Структура проекта

```
backend/
├── src/main/java/com/example/lexilappbackend/
│   ├── LexilAppBackendApplication.java
│   ├── controller/
│   ├── entity/
│   ├── repository/
│   └── service/
├── src/main/resources/
│   └── application.properties
├── pom.xml
└── README.md
```

### Добавление новых функций

1. Создайте entity в пакете `entity`
2. Создайте repository в пакете `repository`
3. Реализуйте бизнес-логику в service
4. Создайте REST контроллер в пакете `controller`

## Лицензия

Этот проект является частью LexilApp.
