# User Service Tests (JDBC + PostgreSQL)

## Структура базы данных

Используется база данных `UserServiceDB` с таблицей `users`.

CRUD-операции реализованы в классе UserDao:

Create	createUser
Read	getUsernameByEmail, userExists
Update	updateUserEmail
Delete	deleteUser, deleteUserByUsername

Запуск тестов
В корне проекта выполните команду:
mvn clean test

Ожидаемый результат:

BUILD SUCCESS
