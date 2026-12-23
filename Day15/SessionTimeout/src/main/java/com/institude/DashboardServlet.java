package com.institude;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response) throws IOException {

        HttpSession session = request.getSession(false);

        // Check session and login status

        if (session == null ||
            !Boolean.TRUE.equals(session.getAttribute("loggedIn"))) {

            response.sendRedirect("login?message=expired");

            return;
        }

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String username =
            (String) session.getAttribute("username");

        out.println("<h2>Welcome to Student Dashboard</h2>");

        out.println("Username: " + username);

        out.println("<br><br>");

        out.println("<a href='logout'>Logout</a>");
    }
}