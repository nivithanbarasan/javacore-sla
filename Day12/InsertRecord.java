package com.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class InsertRecord {

	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/EmpDB";
		String username="root";
		String password="root";
		 try {
	    	  Connection con=DriverManager.getConnection(url,username,password);
	    	  Statement st=con.createStatement();
	    	  st.executeUpdate("insert into student2 values(2,'nivitha',100,'thanjavur')");
	    	  st.executeUpdate("insert into student2 values(3,'swetha',98,'trichy')");
	    	  st.executeUpdate("insert into student2 values(4,'anu',90,'thanjavur')");
	    	  System.out.println("record updated successfully");
	    	  con.close();
		 }
	      catch(SQLException e)
	      {
	    	  e.printStackTrace();
	      }

	}

}
