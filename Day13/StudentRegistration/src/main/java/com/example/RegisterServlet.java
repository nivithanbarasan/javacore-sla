
package com.example;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        response.setContentType("text/html");

        String name = request.getParameter("studentName");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String course = request.getParameter("course");

        response.getWriter().println("<html><body>");

        response.getWriter().println("<h2>Registration Successful</h2>");

        response.getWriter().println("<p>Student Name: " + name + "</p>");

        response.getWriter().println("<p>Email: " + email + "</p>");

        response.getWriter().println("<p>Phone Number: " + phone + "</p>");

        response.getWriter().println("<p>Course: " + course + "</p>");

        response.getWriter().println("</body></html>");
    }
}
