package com.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class ShowStudentDetailsPrepare {

	public static void main(String[] args) {
		// Accept student ID and display student details.
		String url="jdbc:mysql://Localhost:3306/Empdb";
		String username="root";
		String password="root";
		try {
			Scanner sc=new Scanner(System.in);
			Connection con=DriverManager.getConnection(url,username,password);
			System.out.println("enter the id");
			int id=sc.nextInt();
			String query="select * from student2 where id=?";
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setInt(1, id);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				System.out.println(" id "+rs.getInt("id"));
				System.out.println(" name"+rs.getString("name"));
				System.out.println(" mark"+rs.getInt("mark"));
				System.out.println(" city"+rs.getString("city"));
			}
			else {
				System.out.println("student not found");
			}
			rs.close();
			sc.close();
			con.close();
		}
		catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
