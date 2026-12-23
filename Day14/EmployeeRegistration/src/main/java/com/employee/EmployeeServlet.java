package com.employee;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class EmployeeServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        int empId = Integer.parseInt(
            request.getParameter("emp_id")
        );

        String name = request.getParameter("name");

        String email = request.getParameter("email");

        String department = request.getParameter("department");

        double salary = Double.parseDouble(
            request.getParameter("salary")
        );

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO employee VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, empId);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, department);
            ps.setDouble(5, salary);

            int result = ps.executeUpdate();

            if (result > 0) {

                out.println("<h2>Employee Registered Successfully!</h2>");

            } else {

                out.println("<h2>Employee Registration Failed!</h2>");

            }

            ps.close();
            con.close();

        } catch (Exception e) {

            out.println("<h2>Error: Employee Registration Failed!</h2>");

            e.printStackTrace();
        }
    }
}