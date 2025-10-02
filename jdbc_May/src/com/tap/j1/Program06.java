package com.tap.j1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Program06 {
	private static final Scanner scanner=new Scanner(System.in);
	private static final  String URL="jdbc:mysql://localhost:3306/jdbc_may";
	private static final  String USERNAME="root";
	private static final String PASSWORD="mohan@123";
	private static final String INSERT_QUERY="update Employee set salary=salary+? "
			+ "where department=?";
			


	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);
			System.out.println("Enter the increment value");
			int increment=scanner.nextInt();
			System.out.println("Enter the department");
			String dept=scanner.next();
			stmt.setInt(1, increment);
			stmt.setString(2,dept);
			int res = stmt.executeUpdate();
			System.out.println(res);

		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}

	}

}
//UPDATE SALARY AND RETERIVE DEPARTMENT TAKING USER INPUT