package com.tap.j1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Program03 {

	private static final String URL="jdbc:mysql://localhost:3306/jdbc_may";
    private static final String USERNAME="root";
    private static final String PASSWORD="mohan@123";
    private static final String DELETE_QUERY="DELETE  from `Employee` where `id`=0";

			public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);
			
			Statement stmt = con.createStatement();	
			
			 int res = stmt.executeUpdate(DELETE_QUERY);
			 System.out.println(res);

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
}
//DELETE THE VALUES FROM TABLES