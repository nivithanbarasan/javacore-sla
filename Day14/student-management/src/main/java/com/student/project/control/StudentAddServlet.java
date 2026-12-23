package com.student.project.control;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.student.project.dao.StudentDAO;
import com.student.project.model.Student;

public class StudentAddServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentDAO dao = new StudentDAO();

    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        String phone = request.getParameter("phone");

        if (isBlank(name) || isBlank(email) || isBlank(course) || isBlank(phone)
                || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Enter all fields and a valid email");
            return;
        }

        try {
            Student s = new Student(
                    name.trim(),
                    email.trim(),
                    course.trim(),
                    phone.trim());

            dao.insertStudent(s);

            response.sendRedirect(request.getContextPath() + "/student");
        }
        catch (Exception e) {
            throw new ServletException("Unable to add student. Check for duplicate email", e);
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
