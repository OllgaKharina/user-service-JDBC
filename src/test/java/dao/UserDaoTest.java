package dao;

import static org.junit.jupiter.api.Assertions.*;

import logger.TestLogger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserDaoTest {

    private final UserDao userDao = new UserDao();

    private final String testUsername = "test_user";
    private final String testEmail = "test_user@mail.com";
    private final String updatedEmail = "updated_user@mail.com";

    @BeforeEach
    void setUp() throws Exception {
        // Гарантируем чистое состояние БД
        userDao.deleteUserByUsername(testUsername);
        userDao.deleteUser(testEmail);
        userDao.deleteUser(updatedEmail);

        // Очищаем MongoDB логи
        TestLogger.clearLogs();
    }

    @AfterEach
    void tearDown() throws Exception {
        // Финальная очистка данных
        userDao.deleteUserByUsername(testUsername);
        userDao.deleteUser(testEmail);
        userDao.deleteUser(updatedEmail);
    }

    @Test
    void shouldCreateUser() throws Exception {
        try {
            userDao.createUser(testUsername, testEmail);
            TestLogger.log(
                    "CREATE_USER",
                    "User created: " + testUsername,
                    "SUCCESS"
            );

            boolean exists = userDao.userExists(testEmail);
            assertTrue(exists, "Пользователь должен быть создан");

            TestLogger.log(
                    "CHECK_USER_EXISTS",
                    "User exists check passed",
                    "SUCCESS"
            );
        } catch (Exception e) {
            TestLogger.log(
                    "CREATE_USER",
                    e.getMessage(),
                    "ERROR"
            );
            throw e;
        }
    }

    @Test
    void shouldDeleteUser() throws Exception {
        try {
            userDao.createUser(testUsername, testEmail);

            userDao.deleteUserByUsername(testUsername);
            TestLogger.log(
                    "DELETE_USER",
                    "User deleted: " + testUsername,
                    "SUCCESS"
            );

            boolean exists = userDao.userExists(testEmail);
            assertFalse(exists, "Пользователь должен быть удалён");
        } catch (Exception e) {
            TestLogger.log(
                    "DELETE_USER",
                    e.getMessage(),
                    "ERROR"
            );
            throw e;
        }
    }

    @Test
    void shouldReadUserByEmail() throws Exception {
        try {
            userDao.createUser(testUsername, testEmail);

            String username = userDao.getUsernameByEmail(testEmail);
            assertEquals(
                    testUsername,
                    username,
                    "Username должен корректно читаться из БД"
            );

            TestLogger.log(
                    "READ_USER",
                    "User read by email: " + testEmail,
                    "SUCCESS"
            );
        } catch (Exception e) {
            TestLogger.log(
                    "READ_USER",
                    e.getMessage(),
                    "ERROR"
            );
            throw e;
        }
    }

    @Test
    void shouldUpdateUserEmail() throws Exception {
        try {
            userDao.createUser(testUsername, testEmail);

            userDao.updateUserEmail(testUsername, updatedEmail);
            TestLogger.log(
                    "UPDATE_EMAIL",
                    "Email updated for user: " + testUsername,
                    "SUCCESS"
            );

            boolean existsOld = userDao.userExists(testEmail);
            boolean existsNew = userDao.userExists(updatedEmail);

            assertFalse(existsOld, "Старый email не должен существовать");
            assertTrue(existsNew, "Новый email должен быть сохранён");
        } catch (Exception e) {
            TestLogger.log(
                    "UPDATE_EMAIL",
                    e.getMessage(),
                    "ERROR"
            );
            throw e;
        }
    }
}
