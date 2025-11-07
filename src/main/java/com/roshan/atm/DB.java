package com.roshan.atm;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DB {
    private static String URL;
    private static String USER;
    private static String PASSWORD;

    static {
        try (InputStream in = DB.class.getClassLoader().getResourceAsStream("application.properties")) {
            Properties p = new Properties();
            if (in != null) p.load(in);
            URL = p.getProperty("db.url", "jdbc:mysql://localhost:3306/bank?useSSL=false&allowPublicKeyRetrieval=true");
            USER = p.getProperty("db.user", "root");
            PASSWORD = p.getProperty("db.password", "");
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            throw new RuntimeException("Failed to load DB config", e);
        }
    }

    public static Connection getConnection() throws java.sql.SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
