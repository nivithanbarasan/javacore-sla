
//package com.jdbc;
////
////import java.sql.Connection;
////import java.sql.DriverManager;
////import java.sql.SQLException;
//////import java.sql.prepareStatement;
////import java.sql.Statement;
//
//public class PreparedStatement{
//
//    public static void main(String[] args) {
//
////        String url = "jdbc:mysql://localhost:3306/EmpDB";
////        String username = "root";
////        String password = "root";
////
////        try {
////        	Scanner sc=new Scanner(System.in);
////            Connection con = DriverManager.getConnection(url, username, password);
////
////            System.out.println("enter the id");
////            int id=sc.nextInt();
////            System.out.println("enter the name");
////            String name=sc.next();
////            System.out.println("enter the mark");
////            int mark=sc.nextInt();
////            System.out.println("enter the city");
////            String city=sc.next();
////            String query="insert into student2 values(?,?,?,?)";
////       
////        	try(PreparedStatement ps=con.prepareStatement(query))
////            ps.setInt(1, id);
////            ps.setString(2, name);
////            ps.setInt(3, mark);
////            ps.setString(4, city);
////            int result = ps.executeUpdate();
////            if (result > 0) {
////                System.out.println("Record inserted successfully");
////            
////            
////            Statement st = con.createStatement();
////            
////            
////            st.close();
////            con.close();
////            
////
////        } 
////           catch (SQLException e) {
////            e.printStackTrace();
////        }
//    }
//}