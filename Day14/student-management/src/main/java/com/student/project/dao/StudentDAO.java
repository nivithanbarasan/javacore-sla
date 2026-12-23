
package com.student.project.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.student.project.model.Student;
import com.student.project.util.DBConnection;

public class StudentDAO {

    // CREATE - Insert Student
    public boolean insertStudent(Student s) throws SQLException {

        String sql = "INSERT INTO students (name, email, course, phone) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setString(4, s.getPhone());

            return ps.executeUpdate() == 1;
        }
    }

    // READ ALL - Get All Students
    public List<Student> getAllStudents() throws SQLException {

        List<Student> list = new ArrayList<>();

        String sql = "SELECT * FROM students ORDER BY id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }

        return list;
    }

    // READ ONE - Get Student By ID
    public Student getStudentById(int id) throws SQLException {

        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }

        return null;
    }

    // UPDATE - Update Student
    public boolean updateStudent(Student s) throws SQLException {

        String sql = "UPDATE students SET name=?, email=?, course=?, phone=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setString(4, s.getPhone());
            ps.setInt(5, s.getId());

            return ps.executeUpdate() == 1;
        }
    }

    // DELETE - Delete Student
    public boolean deleteStudent(int id) throws SQLException {

        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() == 1;
        }
    }

    // MAP ROW - Convert ResultSet into Student Object
    private Student mapRow(ResultSet rs) throws SQLException {

        return new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("course"),
            rs.getString("phone")
        );
    }
}

