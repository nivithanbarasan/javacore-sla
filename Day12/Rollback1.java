package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Rollback1 {

		    public static void main(String[] args) throws Exception {

		        Connection con = DriverManager.getConnection(
		            "jdbc:mysql://localhost:3306/college_db",
		            "root",
		            "password"
		        );

		        con.setAutoCommit(false);

		        PreparedStatement ps = con.prepareStatement(
		            "INSERT INTO student VALUES(?,?,?)"
		        );

		        ps.setInt(1, 103);
		        ps.setString(2, "Kumar");
		        ps.setInt(3, 75);

		        ps.executeUpdate();

		        con.rollback();

		        System.out.println("Transaction rolled back");

		        con.close();
		    }
		}

