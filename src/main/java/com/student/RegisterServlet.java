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

        if (fullName == null || fullName.trim().isEmpty() ||
                email == null || email.trim().isEmpty() ||
                department == null || department.trim().isEmpty() ||
                semesterStr == null || admissionDateStr == null) {
            out.println("<h3 style='color:red;'>All required fields must be filled!</h3><a href='register.html'>Go Back</a>");
            return;
        }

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
                out.println("<!DOCTYPE html><html><head><link rel='stylesheet' href='css/style.css'></head><body>");
                out.println("<div class='container'><h2 style='color:green;'>Student Registered Successfully!</h2>");
                out.println("<a class='btn' href='register.html'>Register Another</a> ");
                out.println("<a class='btn' href='list'>View All Students</a></div></body></html>");
            }
        } catch (SQLIntegrityConstraintViolationException e) {
            out.println("<h3 style='color:red;'>Error: Email already registered!</h3><a href='register.html'>Try Again</a>");
        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Database Error: " + e.getMessage() + "</h3><a href='register.html'>Go Back</a>");
        }
    }
}
