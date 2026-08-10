package com.students;
// This file's ONE job: connect to the MySQL database.
// Simple explanation: yeh class database ka "phone number" aur "password" rakhti hai,
// aur ek connection banake deti hai jab bhi koi servlet maange.

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {

	private static final String URL =
        "jdbc:mysql://" +
        System.getenv().getOrDefault("DB_HOST", "localhost") +
        ":3306/" +
        System.getenv().getOrDefault("DB_NAME", "student_db");

	private static final String USER =
        System.getenv().getOrDefault("DB_USER", "studentapp");

	private static final String PASSWORD =
        System.getenv().getOrDefault("DB_PASSWORD", "student@123");

    // This method gives a fresh connection to the database
    public static Connection getConnection() throws SQLException {
        try {
            // Loads the MySQL driver (tells Java "MySQL se baat karni hai")
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL Driver not found. Add mysql-connector-j jar to lib folder.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
