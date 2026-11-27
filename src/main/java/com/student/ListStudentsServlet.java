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

        out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'><title>Students | StudentHub</title><link rel='stylesheet' href='css/style.css'></head><body>");
        out.println("<header class='header'><div class='container navbar'><h2 class='logo'>Student<span>Hub</span></h2><nav><a href='index.html'>Home</a><a href='register.html'>Register</a><a href='search.html'>Search</a><a href='list' class='active'>Students</a></nav></div></header>");
        out.println("<main class='page-section'><div class='container'><div class='table-card'>");
        out.println("<div class='table-header-bar'><div><h2 class='page-title'>Registered Students</h2><p class='page-subtitle' style='margin-bottom:0;'>View, edit, or remove student academic records.</p></div>");
        out.println("<div class='form-actions'><a class='btn blue-btn' href='register.html'>+ Add Student</a> <a class='btn outline-btn' href='search.html'>Search</a></div></div>");
        out.println("<div class='table-wrapper'><table><thead><tr><th>ID</th><th>Full Name</th><th>Email</th><th>Phone</th><th>Department</th><th>Semester</th><th>Admission Date</th><th>Actions</th></tr></thead><tbody>");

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
                out.println("<td><strong>#" + id + "</strong></td>");
                out.println("<td>" + rs.getString("full_name") + "</td>");
                out.println("<td>" + rs.getString("email") + "</td>");
                out.println("<td>" + (rs.getString("phone") != null ? rs.getString("phone") : "-") + "</td>");
                out.println("<td><span class='badge'>" + rs.getString("department") + "</span></td>");
                out.println("<td>Sem " + rs.getInt("semester") + "</td>");
                out.println("<td>" + rs.getDate("admission_date") + "</td>");
                out.println("<td><a class='action-edit' href='update?id=" + id + "'>Edit</a> <a class='action-delete' href='delete?id=" + id + "' onclick=\"return confirm('Delete this student record?');\">Delete</a></td>");
                out.println("</tr>");
            }
            if (!hasRecords) {
                out.println("<tr><td colspan='8' style='text-align:center; padding:25px; color:#64748b;'>No student records found.</td></tr>");
            }
        } catch (Exception e) {
            out.println("<tr><td colspan='8' style='color:#dc2626;'>Error: " + e.getMessage() + "</td></tr>");
        }
        out.println("</tbody></table></div></div></div></main><footer><p>© 2026 StudentHub | Student Management System</p></footer></body></html>");
    }
}