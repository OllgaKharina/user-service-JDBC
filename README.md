# User Service Tests (JDBC + PostgreSQL)

## Структура базы данных

Используется база данных `UserServiceDB` с таблицей `users`.

CRUD-операции реализованы в классе UserDao:

Create	createUser
Read	getUsernameByEmail, userExists
Update	updateUserEmail
Delete	deleteUser, deleteUserByUsername

## 📝 Логирование в MongoDB

Для логирования используется MongoDB.

Коллекция: `test_logs`  
База данных: `test_logs_db`

Каждый тест логирует:
- имя теста
- действие (CREATE / READ / UPDATE / DELETE)
- результат выполнения
- timestamp
Логи можно просмотреть через **MongoDB Compass**.

##  Запуск проекта

### 1. Запустить PostgreSQL
Создать БД и таблицу `users`

### 2. Запустить MongoDB
MongoDB должен быть доступен по адресу:
mongodb://localhost:27017

Запуск тестов
В корне проекта выполните команду:
mvn clean test

Ожидаемый результат:

BUILD SUCCESS
