package com.students;
// This file's ONE job: take form data from index.html and save it in the database.
// Simple explanation: jab user "Add Student" button dabata hai,
// yeh servlet naam/email pakadta hai aur database mein insert karta hai.

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// "/add" means: form action="add" in index.html will come here
@WebServlet("/add")
public class AddStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Step 1: Read the values user typed in the form
        String name = request.getParameter("name");
        String email = request.getParameter("email");

        // Step 2: Save them into the database
        String sql = "INSERT INTO students (name, email) VALUES (?, ?)";

        try (Connection conn = DBConnect.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, email);
            stmt.executeUpdate();  // this actually saves the data

        } catch (SQLException e) {
            throw new ServletException("Database error: " + e.getMessage(), e);
        }

        // Step 3: After saving, send the user to the "view all students" page
        response.sendRedirect("view");
    }
}
