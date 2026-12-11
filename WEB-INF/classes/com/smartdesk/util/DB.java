
package com.smartdesk.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DB {

    private DB() {}

    private static final String URL =
        "jdbc:mysql://localhost:3306/smartdesk_db?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";

    // Enter the same password used in DBConnection.java
    private static final String PASSWORD = "p@1236";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found.", e);
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
