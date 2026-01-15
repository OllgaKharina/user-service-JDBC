package dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        // Гарантируем чистое состояние перед каждым тестом
        userDao.deleteUserByUsername(testUsername);
        userDao.deleteUser(updatedEmail);
    }

    @AfterEach
    void cleanUp() throws Exception {
        // Чистим данные после тестов
        userDao.deleteUserByUsername(testUsername);
        userDao.deleteUser(updatedEmail);
    }

    @Test
    void shouldCreateUser() throws Exception {
        userDao.createUser(testUsername, testEmail);

        boolean exists = userDao.userExists(testEmail);

        assertTrue(exists, "Пользователь должен быть создан");
    }

    @Test
    void shouldDeleteUser() throws Exception {
        userDao.createUser(testUsername, testEmail);

        userDao.deleteUserByUsername(testUsername);

        boolean exists = userDao.userExists(testEmail);

        assertFalse(exists, "Пользователь должен быть удалён");
    }

    @Test
    void shouldReadUserByEmail() throws Exception {
        userDao.createUser(testUsername, testEmail);

        String username = userDao.getUsernameByEmail(testEmail);

        assertEquals(testUsername, username, "Username должен корректно читаться из БД");
    }

    @Test
    void shouldUpdateUserEmail() throws Exception {
        userDao.createUser(testUsername, testEmail);

        userDao.updateUserEmail(testUsername, updatedEmail);

        boolean existsOld = userDao.userExists(testEmail);
        boolean existsNew = userDao.userExists(updatedEmail);

        assertFalse(existsOld, "Старый email не должен существовать");
        assertTrue(existsNew, "Новый email должен быть сохранён");
    }
}
