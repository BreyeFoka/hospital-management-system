// db/DB.java
package db;
import java.sql.*;

public class DB {
    // Connection settings come from the environment, with local-development defaults.
    private static final String URL = env("HMS_DB_URL", "jdbc:mysql://localhost:3306/hospital_db");
    private static final String USER = env("HMS_DB_USER", "root");
    private static final String PASSWORD = env("HMS_DB_PASSWORD", "");

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isEmpty() ? fallback : value;
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
