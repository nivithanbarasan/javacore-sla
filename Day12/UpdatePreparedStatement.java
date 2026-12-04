package com.jdbc;
import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
public class UpdatePreparedStatement {

	public static void main(String[] args) {
		        String url = "jdbc:mysql://localhost:3306/EmpDB";
		        String username = "root";
		        String password = "root";

		        try {
		        	Scanner sc=new Scanner(System.in);
		            Connection con = DriverManager.getConnection(url, username, password);
		           // Accept student ID and update the mark.
		            System.out.println("enter the id");
		            int id=sc.nextInt();

		            
		            System.out.println("enter the mark");
		            int mark=sc.nextInt();
		            
		            String query="update student2 set mark=? where id=? ";
		            PreparedStatement ps=con.prepareStatement(query);
		         
		            ps.setInt(1,mark);
		            ps.setInt(2, id);
		            
		            
		            int result = ps.executeUpdate();
		            if (result > 0) {
		                System.out.println("Record inserted successfully");
		            }
		            else {
		                System.out.println("Student ID not found");
		            }
		           
		            ps.close();
		            sc.close();
		            con.close();

		        } catch (SQLException e) {
		            e.printStackTrace();
		        }
	}

}
