package com.tap.j1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Program07 {

	private static final Scanner scanner = new Scanner(System.in);
	private static final String URL="jdbc:mysql://localhost:3306/jdbc_may";
	private static final String USERNAME="root";
	private static final String PASSWORD="mohan@123";
	private static final String INSERT_QUERY="insert into Employee(id,name,email,department,salary)"
			+ "values(?,?,?,?,?)";


	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);
			System.out.println("Enter the id");
			int id = scanner.nextInt();
			System.out.println("Enter the name");
			String name = scanner.next();
			System.out.println("Enter the email");
			String email = scanner.next();
			System.out.println("Enter the department");
			String department = scanner.next();
			System.out.println("Enter the salary");
			int salary = scanner.nextInt();

			stmt.setInt(1, id);
			stmt.setString(2, name);
			stmt.setString(3, email);
			stmt.setString(4, department);
			stmt.setInt(5, salary);


			int res = stmt.executeUpdate();
			System.out.println(res);
		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {

			e.printStackTrace();
		}

	}

}
//INSERT THE ALL THE VALUES USING ? AND IT TAKES THE USER INPUT