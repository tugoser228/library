# Library Management System

REST API системы управления библиотекой на Kotlin и Spring Boot. Учебный проект (практики 1–5).

## Стек

- Kotlin, Spring Boot 3.2
- Spring Data JPA, MySQL 8
- Spring Security (аутентификация по email и паролю, сессии, BCrypt)
- JUnit 5, Mockito, MockMvc

## Структура

- `entity` — Author, Book, Category, User, Loan
- `repository` — Spring Data JPA репозитории
- `service` — бизнес-логика (выдача и возврат книг)
- `controller` — REST-контроллеры
- `dto` — объекты для обмена данными с клиентом
- `config` — безопасность и загрузка тестовых данных

## Запуск

1. Установите JDK 17 и MySQL 8, создайте базу:
   ```sql
   CREATE DATABASE library_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
2. Создайте файл `src/main/resources/application-local.properties`:
   ```properties
   spring.datasource.password=ВАШ_ПАРОЛЬ_MYSQL
   ```
   Если пользователь не `root`, задайте также `spring.datasource.username`.
3. Запустите:
   ```
   mvn spring-boot:run
   ```
   Приложение работает на `http://localhost:8081`. При запуске создаются тестовые данные.

## Тесты

```
mvn test
```

Unit-тесты сервисов (Mockito), тесты репозиториев (`@DataJpaTest`), интеграционные тесты контроллеров (`@SpringBootTest` + MockMvc). Тесты используют ту же базу MySQL, изменения откатываются.

## Аутентификация

Вход: `POST /api/auth/login`

```json
{ "email": "admin@library.com", "password": "password123" }
```

Выход: `POST /api/auth/logout`. Остальные запросы `/api/**` требуют входа, иначе 401.
Тестовые пользователи: `admin@library.com` и `librarian@library.com`, пароль `password123`.

## API

| Ресурс | Методы |
|---|---|
| `/api/books` | GET, GET `/{id}`, POST, PUT `/{id}`, DELETE `/{id}`, GET `/search?title=`, GET `/available` |
| `/api/authors` | GET, GET `/{id}`, POST, PUT `/{id}`, DELETE `/{id}`, GET `/search?name=` |
| `/api/categories` | GET, GET `/{id}`, POST, PUT `/{id}`, DELETE `/{id}`, GET `/search?name=` |
| `/api/users` | GET, GET `/{id}`, GET `/email/{email}` |
| `/api/loans` | GET, GET `/{id}`, GET `/user/{userId}`, GET `/overdue`, POST (выдать книгу), POST `/{id}/return` (вернуть) |