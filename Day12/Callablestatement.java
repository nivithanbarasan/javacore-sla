package com.jdbc;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class Callablestatement {

		    public static void main(String[] args) throws Exception {

		        Connection con = DriverManager.getConnection(
		            "jdbc:mysql://localhost:3306/college_db",
		            "root",
		            "password"
		        );

		        CallableStatement cs =
		            con.prepareCall("{call insertStudent(?,?,?)}");

		        cs.setInt(1, 101);
		        cs.setString(2, "Arun");
		        cs.setInt(3, 85);

		        cs.execute();

		        System.out.println("Student inserted successfully");

		        con.close();
		    }
		}
