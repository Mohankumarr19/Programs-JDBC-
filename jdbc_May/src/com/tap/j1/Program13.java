package com.tap.j1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class Program13 {
	private static  Scanner scanner=new Scanner(System.in);
	private static final String URL = "jdbc:mysql://localhost:3306/jdbc_may";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "mohan@123";
	private static Connection connection;
	private static CallableStatement call;

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			call = connection.prepareCall("{call emp_count_sal(?)}");
			System.out.println("Enter the salary");
			int  dep=scanner.nextInt();
			call.setInt(1, dep);
			call.registerOutParameter(1, Types.INTEGER);
			call.execute();
			int res = call.getInt(1);
			System.out.println(res);
			

		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {

			e.printStackTrace();
		}

	}
}

//COUNT THE NUMBER OF EMPLOYEE salary is greater than SPECFIC Salary 

		

