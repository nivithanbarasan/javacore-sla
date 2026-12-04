	package com.jdbc;
import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AcceptPrepared {

	public static void main(String[] args) {
		// Accept city and display students from that city.
		
				        String url = "jdbc:mysql://localhost:3306/EmpDB";
				        String username = "root";
				        String password = "root";

				        try {
				        	Scanner sc=new Scanner(System.in);
				            Connection con = DriverManager.getConnection(url, username, password);
				           // Accept student ID and update the mark.
				            System.out.println("enter the city");
				            String city=sc.next();
				            
				            String query="select * from student2  where city=? ";
				            PreparedStatement ps=con.prepareStatement(query);
				         
				            ps.setString(1,city);
				            
				            ResultSet rs=ps.executeQuery();
				            boolean found=false;
				            while(rs.next()) {
				            	found=true;
				                System.out.println("id "+rs.getInt("id"));
				                System.out.println("name"+rs.getString("name"));
				                System.out.println("mark "+rs.getInt("mark"));
				                System.out.println("city "+rs.getString("city"));
				            }
				            if(!found) {
				                System.out.println("Student city not found");
				            }
				           
				            ps.close();
				            sc.close();
				            con.close();
				            rs.close();

				        } catch (SQLException e) {
				            e.printStackTrace();
				        }
	}

}
