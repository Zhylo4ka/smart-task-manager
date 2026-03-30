# Smart Task Manager

Мини-проект на Java Spring Boot для управления задачами.

## Описание
Приложение реализует REST API для работы с задачами, пользователями и категориями.
Данные хранятся в базе H2.
Также реализован импорт задач из внешнего JSON API.

## Технологии
- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok

## Возможности
- CRUD для задач
- CRUD для пользователей
- CRUD для категорий
- Связь User -> Task
- Связь Category -> Task
- Импорт задач из API

## Запуск
1. Запустить `TaskmanagerApplication`
2. Открыть http://localhost:8080