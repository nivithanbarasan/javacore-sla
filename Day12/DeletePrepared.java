package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import java.sql.SQLException;
import java.util.Scanner;

public class DeletePrepared {

	public static void main(String[] args) {
		// Accept student ID and delete the record.
		 String url = "jdbc:mysql://localhost:3306/EmpDB";
	        String username = "root";
	        String password = "root";

	        try {
	        	Scanner sc=new Scanner(System.in);
	            Connection con = DriverManager.getConnection(url, username, password);
	           // Accept student ID and update the mark.
	            System.out.println("enter the id");
	            int id=sc.nextInt();
	            
	            String query="delete from student2 where id=? ";
	            PreparedStatement ps=con.prepareStatement(query);
	         
	            ps.setInt(1,id);
	            
	            int rs=ps.executeUpdate();
	            
	            if(rs>0) {
	                System.out.println("student record deleted");
	            }
	            else {
	            	System.out.println("id not found");
	            }
	           
	            ps.close();
	            sc.close();
	            con.close();
	          

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	}

}
