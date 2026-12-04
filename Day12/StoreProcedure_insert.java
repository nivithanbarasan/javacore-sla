package com.jdbc;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;



public class StoreProcedure_insert {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/EmpDB";
        String username = "root";
        String password = "root";
        try {
        	Connection con=DriverManager.getConnection(url,username,password);
        	CallableStatement cs=con.prepareCall("{call  empdb.new_procedure(?,?,?,?)}");
        	cs.setInt(1,8);
        	cs.setString(2,"malar");
        	cs.setInt(3, 85);
        	cs.setString(4,"coimbatore");
        	 
        	cs.execute();
        	System.out.println("Record inserted successfully");
        	con.close();
        	}
        catch(SQLException e) {
        	e.printStackTrace();
        }

	}

}
