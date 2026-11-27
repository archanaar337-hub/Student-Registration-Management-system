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
import java.sql.ResultSet;

@WebServlet("/update")
public class UpdateStudentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        int id = Integer.parseInt(request.getParameter("id"));

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM students WHERE student_id = ?")) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                out.println("<!DOCTYPE html><html lang='en'><head><meta charset='UTF-8'><title>Update Student | StudentHub</title><link rel='stylesheet' href='css/style.css'></head><body>");
                out.println("<header class='header'><div class='container navbar'><h2 class='logo'>Student<span>Hub</span></h2><nav><a href='index.html'>Home</a><a href='register.html'>Register</a><a href='search.html'>Search</a><a href='list' class='active'>Students</a></nav></div></header>");
                out.println("<main class='page-section'><div class='container'><div class='card-box'>");
                out.println("<h2 class='page-title'>Update Student Details</h2><p class='page-subtitle'>Modify the student information and save changes.</p>");
                out.println("<form action='update' method='post'>");
                out.println("<input type='hidden' name='student_id' value='" + id + "'>");
                out.println("<div class='form-group'><label>Full Name *</label><input type='text' name='full_name' value='" + rs.getString("full_name") + "' required></div>");
                out.println("<div class='form-grid'><div class='form-group'><label>Email *</label><input type='email' name='email' value='" + rs.getString("email") + "' required></div>");
                out.println("<div class='form-group'><label>Phone</label><input type='text' name='phone' value='" + (rs.getString("phone") != null ? rs.getString("phone") : "") + "'></div></div>");
                out.println("<div class='form-grid'><div class='form-group'><label>Department *</label><input type='text' name='department' value='" + rs.getString("department") + "' required></div>");
                out.println("<div class='form-group'><label>Semester *</label><input type='number' name='semester' min='1' max='8' value='" + rs.getInt("semester") + "' required></div></div>");
                out.println("<div class='form-group'><label>Admission Date *</label><input type='date' name='admission_date' value='" + rs.getDate("admission_date") + "' required></div>");
                out.println("<div class='form-actions'><button type='submit' class='btn blue-btn'>Update Student</button> <a class='btn outline-btn' href='list'>Cancel</a></div>");
                out.println("</form></div></div></main><footer><p>© 2026 StudentHub | Student Management System</p></footer></body></html>");
            }
        } catch (Exception e) {
            out.println("<h3 style='color:red;'>Error: " + e.getMessage() + "</h3>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("student_id"));
        String fullName = request.getParameter("full_name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String department = request.getParameter("department");
        int semester = Integer.parseInt(request.getParameter("semester"));
        Date admissionDate = Date.valueOf(request.getParameter("admission_date"));

        String sql = "UPDATE students SET full_name=?, email=?, phone=?, department=?, semester=?, admission_date=? WHERE student_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, fullName.trim());
            pstmt.setString(2, email.trim());
            pstmt.setString(3, (phone != null && !phone.trim().isEmpty()) ? phone.trim() : null);
            pstmt.setString(4, department.trim());
            pstmt.setInt(5, semester);
            pstmt.setDate(6, admissionDate);
            pstmt.setInt(7, id);
            pstmt.executeUpdate();
            response.sendRedirect("list");
        } catch (Exception e) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println("<h3 style='color:red;'>Update Failed: " + e.getMessage() + "</h3><a href='list'>Back</a>");
        }
    }
}
