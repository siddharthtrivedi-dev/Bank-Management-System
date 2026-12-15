package bank.management.system;

import java.sql.*;

public class Conn {
    Connection connection;
    Statement statement;

    public Conn() {
        try {
            String url = System.getenv("DB_URL");
            String user = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");

            if (url == null || user == null || password == null) {
                throw new SQLException("Database environment variables are missing.");
            }

            connection = DriverManager.getConnection(url, user, password);
            statement = connection.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
