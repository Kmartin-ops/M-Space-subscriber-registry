 package com.mspace.dao;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBUtil {

    private static String url;
    private static String username;
    private static String password;

    static {
        try {
            InputStream input = DBUtil.class
                    .getClassLoader()
                    .getResourceAsStream("db.properties");

            if (input == null) {
                throw new RuntimeException("db.properties not found on classpath");
            }

            Properties props = new Properties();
            props.load(input);

            String driver = props.getProperty("db.driver");
            url            = props.getProperty("db.url");
            username       = props.getProperty("db.username");
            password       = props.getProperty("db.password");

            Class.forName(driver);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load db.properties: " + e.getMessage());
        }
    }


    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, username, password);
    }
}
