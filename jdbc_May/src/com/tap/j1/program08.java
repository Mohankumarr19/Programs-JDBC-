package com.tap.j1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class program08 {

	private static final Scanner scanner = new Scanner(System.in);
	private static final String URL="jdbc:mysql://localhost:3306/jdbc_may";
	private static final String USERNAME="root";
	private static final String PASSWORD="mohan@123";
	private static final String INSERT_QUERY="insert into Employee(id,name,email,department,salary)"
			+ "values(?,?,?,?,?)";
	private static int id;


	public static void main(String[] args) {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);
			
			
			Employee e =getEmployeeDetails();

			stmt.setInt(1, e.getId());
			stmt.setString(2,e. getName());
			stmt.setString(3,e. getEmail());
			stmt.setString(4,e. getDepartment());
			stmt.setInt(5, e.getSalary());


			int res = stmt.executeUpdate();
			System.out.println(res);
		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {

			e.printStackTrace();
		}

	}
	public static Employee getEmployeeDetails() {
		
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
		
		 Employee tempEmp = new Employee(id,name, email,department,salary);
		 return tempEmp;
		
	}

}
//INSERT THE ALL THE VALUES USING ? AND IT TAKES THE USER INPUT and also creating object of employee  
