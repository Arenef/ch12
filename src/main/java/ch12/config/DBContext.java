package ch12.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext {
    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Không tìm thấy org.postgresql.Driver trong classpath!", e);
        }
    }
    public static Connection getConnection() throws SQLException {
        String dbURL = "jdbc:postgresql://aws-1-ap-southeast-1.pooler.supabase.com:5432/postgres?sslmode=require";
        String username = "postgres.hwqwgmcffojrvddwrgdq";
        String password = "helloworldandeveryonee";

        return DriverManager.getConnection(dbURL, username, password);
    }

    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            if (connection != null) {
                System.out.println("Kết nối Supabase PostgreSQL thành công!");
            }
        } catch (SQLException e) {
            for (Throwable t : e) {
                t.printStackTrace();
            }
        }
    }
}