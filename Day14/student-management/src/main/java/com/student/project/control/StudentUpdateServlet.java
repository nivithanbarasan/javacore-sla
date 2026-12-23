package com.student.project.control;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.student.project.dao.StudentDAO;
import com.student.project.model.Student;

@WebServlet("/StudentUpdateServlet")
public class StudentUpdateServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentDAO dao = new StudentDAO();

    protected void doPost(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        try {
            request.setCharacterEncoding("UTF-8");

            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String course = request.getParameter("course");
            String phone = request.getParameter("phone");

            if (name == null || name.isBlank() ||
                email == null || email.isBlank() ||
                course == null || course.isBlank() ||
                phone == null || phone.isBlank()) {

                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "All fields are required");
                return;
            }

            Student s = new Student(
                    id,
                    name.trim(),
                    email.trim(),
                    course.trim(),
                    phone.trim());

            dao.updateStudent(s);

            response.sendRedirect(request.getContextPath() + "/students");

        } catch (Exception e) {
            throw new ServletException("Unable to update student", e);
        }
    }
}