package com.tap.j1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Program02 {

	private static final String URL="jdbc:mysql://localhost:3306/jdbc_may";
	private static final String USERNAME="root";
	private static final String PASSWORD="mohan@123";
	private static String INSERT_QUERY="INSERT into Employee(id,name,email,department,salary)"
			+ "values(6,'Ravi','ravi@gmail.com','IT',25000)";		
	
	public static void main(String[] args) {
		//load the driver
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			
			Statement stmt = con.createStatement();
			
			int res = stmt.executeUpdate(INSERT_QUERY);
			System.out.println(res);	
			
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
}
//INSERT THE VALUES INTO THE TABLE
