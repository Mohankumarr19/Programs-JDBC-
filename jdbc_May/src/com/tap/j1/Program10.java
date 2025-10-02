package com.tap.j1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Iterator;
import java.util.Scanner;

public class Program10 {
	private static final Scanner scanner = new Scanner(System.in);
	private static final String URL="jdbc:mysql://localhost:3306/jdbc_may";
	private static final String USERNAME="root";
	private static final String PASSWORD="mohan@123";
	private static final String INSERT_QUERY="insert into Employee(id,name,email,department,salary)"
			+ "values(?,?,?,?,?)";
	private static int id;

	public static void main(String[] args) {
		String choice=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			PreparedStatement stmt = con.prepareStatement(INSERT_QUERY);
			
			
			do{
				Employee e =program08.getEmployeeDetails();

				stmt.setInt(1, e.getId());
				stmt.setString(2,e. getName());
				stmt.setString(3,e. getEmail());
				stmt.setString(4,e. getDepartment());
				stmt.setInt(5, e.getSalary());


//				int res = stmt.executeUpdate();
//				System.out.println(res);
				stmt.addBatch();
				
				System.out.println("Do you want to create another Employee?(yes/no)");
				choice = scanner.next();
				
			}while(choice.equalsIgnoreCase("yes"));
			
			int[] res = stmt.executeBatch();
			for(int i=0;i<res.length;i++)
			{
				System.out.println(res[i]+" ");
			}
			
		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {

			e.printStackTrace();
		}

	}
	
}
//INSERT THE ALL THE VALUES USING ? AND IT TAKES THE USER INPUT and also creating object of employee  
//create another Employee?(yes/no)"     USING BATCH PROCESSING

		
