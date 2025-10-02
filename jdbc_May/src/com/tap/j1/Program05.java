package com.tap.j1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Program05 {
	
	private static final Scanner scanner = new Scanner(System.in);
	private static final String URL="jdbc:mysql://localhost:3306/jdbc_may";
	private static final String USERNAME="root";
	private static final String PASSWORD="mohan@123";
	private static final String SELECT_QUERY="select * from Employee where "
			+ "department=?";
			
	

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			PreparedStatement stmt = con.prepareStatement(SELECT_QUERY);
			System.out.println("Enter the department");
			String dept=scanner.next();
			stmt.setString(1, dept);
			
			ResultSet res = stmt.executeQuery();
			
			while(res.next())
			{
				int id=res.getInt("id");
				String name=res.getString("name");
				String email=res.getString("email");
				String department=res.getString("department");
				int salary=res.getInt("salary");
				
				System.out.printf("|%d | %-7s | %-17s |%-8s | %-5d|\n"
						,id,name,email,department,salary);				
			}
					
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
}
//BASED ON THE USER ENTER THE DEPARTMENT NAME