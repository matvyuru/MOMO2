# Библиотека — приложение Spring Boot

Практическая работа №2. Приложение с типовой трёхслойной архитектурой на основе Spring.

## Предметная область

«Библиотека»: учёт авторов и книг. Связь «один ко многим» — один автор может написать несколько книг. Модель данных и SQL-скрипт те же, что и в практической работе №1.

## Технологии

- **Spring Boot 3.3.5**
- **Spring MVC** — слой представления
- **Spring Data JPA + Hibernate 6** — слой данных
- **Thymeleaf** — шаблонизатор HTML
- **PostgreSQL** — реляционная СУБД
- **Maven** — сборка проекта

## Архитектура

| Слой | Пакет / файлы | Описание |
|---|---|---|
| Данные | `com.example.library.entity` (`Author`, `Book`), `com.example.library.repository` (`AuthorRepository`, `BookRepository`) | JPA-сущности и репозитории Spring Data |
| Логика | `com.example.library.service` (`LibraryService`) | Spring Bean (`@Service`), CRUD-операции |
| Представление | `com.example.library.controller` (`LibraryController`), `resources/templates/*.html` | Spring MVC-контроллер и шаблоны Thymeleaf |

## База данных

Скрипт создания и заполнения: `src/main/resources/schema.sql`.

Параметры подключения к PostgreSQL задаются в `src/main/resources/application.properties`
(`spring.datasource.url`, `username`, `password`).
