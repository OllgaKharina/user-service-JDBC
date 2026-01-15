package db;

import org.junit.jupiter.api.Test;

import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DbConnectionTest {

    @Test
    void shouldConnectToDatabase() throws Exception {
        Connection connection = DbConnection.getConnection();
        assertNotNull(connection);
        connection.close();
    }
}
