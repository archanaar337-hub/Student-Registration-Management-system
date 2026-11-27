package com.student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/list")
public class ListStudentsServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        String query = request.getParameter("query");

        out.println("<!DOCTYPE html><html><head><title>Students List</title><link rel='stylesheet' href='css/style.css'></head><body>");
        out.println("<div class='container'><h2>Registered Students</h2>");
        out.println("<a class='btn' href='index.html'>Home</a> <a class='btn' href='register.html'>Add Student</a> <a class='btn' href='search.html'>Search</a><br><br>");
        out.println("<table><tr><th>ID</th><th>Full Name</th><th>Email</th><th>Phone</th><th>Department</th><th>Semester</th><th>Admission Date</th><th>Actions</th></tr>");

        String sql = (query != null && !query.trim().isEmpty())
                ? "SELECT * FROM students WHERE CAST(student_id AS CHAR) = ? OR full_name LIKE ?"
                : "SELECT * FROM students ORDER BY student_id ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            if (query != null && !query.trim().isEmpty()) {
                pstmt.setString(1, query.trim());
                pstmt.setString(2, "%" + query.trim() + "%");
            }

            ResultSet rs = pstmt.executeQuery();
            boolean hasRecords = false;
            while (rs.next()) {
                hasRecords = true;
                int id = rs.getInt("student_id");
                out.println("<tr>");
                out.println("<td>" + id + "</td>");
                out.println("<td>" + rs.getString("full_name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + (rs.getString("phone") != null ? rs.getString("phone") : "-") + "</td>");
                out.println("<td>" + rs.getString("department") + "</td>");
                out.println("<td>" + rs.getInt("semester") + "</td>");
                out.println("<td>" + rs.getDate("admission_date") + "</td>");
                out.println("<td><a href='update?id=" + id + "'>Edit</a> | <a href='delete?id=" + id + "' onclick=\"return confirm('Delete this student?');\">Delete</a></td>");
                out.println("</tr>");
            }
            if (!hasRecords) {
                out.println("<tr><td colspan='8' style='text-align:center;'>No student records found.</td></tr>");
            }
        } catch (Exception e) {
            out.println("<tr><td colspan='8' style='color:red;'>Error: " + e.getMessage() + "</td></tr>");
        }
        out.println("</table></div></body></html>");
    }
}
