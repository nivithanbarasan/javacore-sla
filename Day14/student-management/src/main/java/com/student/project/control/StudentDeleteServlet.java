package com.student.project.control;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.student.project.dao.StudentDAO;

@WebServlet("/StudentDeleteServlet")
public class StudentDeleteServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final StudentDAO dao = new StudentDAO();

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            if (id <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Invalid student ID");
                return;
            }

            dao.deleteStudent(id);

            response.sendRedirect(request.getContextPath() + "/students");

        } catch (NumberFormatException e) {

            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid student ID");

        } catch (Exception e) {

            throw new ServletException("Unable to delete the student", e);
        }
    }
}