# StudentHub — Student Registration and Management System

A full-stack Java web application built using **Jakarta EE Servlets**, **JDBC**, **MySQL**, and **Apache Tomcat** with a modern, responsive **StudentHub** UI to manage student registrations and academic records.

## 🚀 Features
* **Student Registration:** Clean, responsive form to register new students with server-side validation and duplicate email protection.
* **View All Students:** Interactive tabular dashboard displaying all registered students with department badges.
* **Search Functionality:** Instant search by Student ID or Full Name.
* **Update Records:** Edit existing student details (Full Name, Email, Phone, Department, Semester, Admission Date).
* **Delete Records:** Remove student records with confirmation prompts.

## 🛠️ Tech Stack
* **Backend:** Java (Jakarta EE 10 Servlets), JDBC
* **Database:** MySQL 8.0
* **Frontend:** HTML5, CSS3 (Responsive Navy & Royal Blue UI)
* **Server & Build Tool:** Apache Tomcat 10.1, Apache Maven

## 📂 Project Structure
```text
src/
└── main/
    ├── java/com/student/
    │   ├── DBConnection.java
    │   ├── RegisterServlet.java
    │   ├── ListStudentsServlet.java
    │   ├── UpdateStudentServlet.java
    │   └── DeleteStudentServlet.java
    └── webapp/
        ├── css/style.css
        ├── index.html
        ├── register.html
        ├── search.html
        └── WEB-INF/web.xml
## **DATABASE SETUP**

CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    phone VARCHAR(15),
    department VARCHAR(80) NOT NULL,
    semester INT NOT NULL,
    admission_date DATE NOT NULL
);
