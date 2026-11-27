package com.student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLIntegrityConstraintViolationException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String fullName = request.getParameter("full_name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String department = request.getParameter("department");
        String semesterStr = request.getParameter("semester");
        String admissionDateStr = request.getParameter("admission_date");

        out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'><title>Registration Status | StudentHub</title><link rel='stylesheet' href='css/style.css'></head><body>");
        out.println("<header class='header'><div class='container navbar'><h2 class='logo'>Student<span>Hub</span></h2><nav><a href='index.html'>Home</a><a href='register.html'>Register</a><a href='search.html'>Search</a><a href='list'>Students</a></nav></div></header>");
        out.println("<main class='page-section'><div class='container'><div class='card-box'>");

        String sql = "INSERT INTO students (full_name, email, phone, department, semester, admission_date) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, fullName.trim());
            pstmt.setString(2, email.trim());
            pstmt.setString(3, (phone != null && !phone.trim().isEmpty()) ? phone.trim() : null);
            pstmt.setString(4, department.trim());
            pstmt.setInt(5, Integer.parseInt(semesterStr));
            pstmt.setDate(6, Date.valueOf(admissionDateStr));

            if (pstmt.executeUpdate() > 0) {
                out.println("<div class='alert-success'>Student Registered Successfully!</div>");
                out.println("<p class='page-subtitle'>The student record has been saved to the database.</p>");
                out.println("<div class='form-actions'><a class='btn blue-btn' href='list'>View All Students</a> <a class='btn outline-btn' href='register.html'>Register Another</a></div>");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            out.println("<div class='alert-error'>Error: This email address is already registered!</div>");
            out.println("<a class='btn blue-btn' href='register.html'>Try Again</a>");
        } catch (Exception e) {
            out.println("<div class='alert-error'>Database Error: " + e.getMessage() + "</div>");
            out.println("<a class='btn blue-btn' href='register.html'>Go Back</a>");
        }

        out.println("</div></div></main><footer><p>© 2026 StudentHub | Student Management System</p></footer></body></html>");
    }
}