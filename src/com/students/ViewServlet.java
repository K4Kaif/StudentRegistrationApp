package com.students;
// This file's ONE job: read all students from database and show them as an HTML table.
// Simple explanation: yeh servlet database se saare students ki list nikalta hai
// aur browser mein table bana ke dikhata hai.

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

// "/view" means: link href="view" in index.html will come here
@WebServlet("/view")
public class ViewServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body style='font-family:Arial; margin:40px;'>");
        out.println("<h2>All Students</h2>");
        out.println("<table border='1' cellpadding='8'>");
        out.println("<tr><th>ID</th><th>Name</th><th>Email</th></tr>");

        String sql = "SELECT * FROM students";

        try (Connection conn = DBConnect.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            // Loop through every row the database gives back
            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getInt("id") + "</td>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("</tr>");
            }

        } catch (SQLException e) {
            throw new ServletException("Database error: " + e.getMessage(), e);
        }

        out.println("</table><br>");
        out.println("<a href='index.html'>Add Another Student</a>");
        out.println("</body></html>");
    }
}
