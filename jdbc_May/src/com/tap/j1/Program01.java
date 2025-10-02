package com.tap.j1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Program01 {

	private static String URL="jdbc:mysql://localhost:3306/jdbc_may";
	private static String USERNAME="root";
	private static String PASSWORD="mohan@123";

	public static void main(String[] args) {
		
		//Load the driver
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
		//Established the connection to database
			Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			
	    //Create sql statement
			
			Statement stmt = con.createStatement();
			
		//Exceute sql statement
			
			ResultSet res=stmt.executeQuery("select * from Employee");
			
		//process the result
//			System.out.println(res);
			System.out.println("----------------------------------------------------");
			
			while(res.next())
			{
				int id = res.getInt("id");
				String name = res.getString("name");
				String email = res.getString("email");
				String department = res.getString("department");
				int salary = res.getInt("salary");
				System.out.printf("|%d | %-7s | %-17s | %-8s| %-5d |\n",id,name,email,department,salary);
			}
			System.out.println("----------------------------------------------------");
		
		} catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
}

//DISPLAY THE DATABASE TABLE
