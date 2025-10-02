package com.tap.j1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Program11 {

	private static final Scanner scanner = new Scanner(System.in);
	private static final String  URL="jdbc:mysql://localhost:3306/jdbc_may";
	private static final String USERNAME="root";
	private static final String PASSWORD="mohan@123";
	public static final String UPDATE_QUERY_AMOUNT="update employee set "
			+ "salary=salary+? where name=?";
	 static Connection connection=null;
	


	public static void main(String[] args)  {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);


			
				transaction();
			







		} catch (ClassNotFoundException e) {

			e.printStackTrace();
		} catch (SQLException e) {

			e.printStackTrace();
		} catch (Exception e) {
			
			e.printStackTrace();
		}

	}


	public static void transaction() throws Exception{
		
		connection.setAutoCommit(false);
		System.out.println("Enter the sender's name");
		String sender = scanner.next();
		System.out.println("Enter the receiver's name");
		String receiver = scanner.next();
		System.out.println("Enter the amount");
		int amount = scanner.nextInt();

		int totalSenders = updateAmount(sender,-amount);
		int totalRecivers = updateAmount(receiver,amount);
		if(isConfirm(totalSenders,totalRecivers))
		{
			connection.commit();
			System.out.println("Transaction is successful......");
		}
		else
		{
			connection.rollback();
			System.err.println("Transaction is failure!!!");
		}
		System.out.println("senders:"+totalSenders);
		System.out.println("recivers:"+totalRecivers);

	}


	

	private static boolean isConfirm(int totalSenders, int totalRecivers) {
		System.out.println("Do  you want to confirm this transcation?(yes/no)");
		String choice=scanner.next();
		
		
		return choice.equalsIgnoreCase("yes") && totalRecivers==1 && totalSenders==1;
	}


	private static int  updateAmount(String user, int amount) throws Exception{

		PreparedStatement statement = connection.prepareStatement(UPDATE_QUERY_AMOUNT);
		statement.setInt(1,amount);
		statement.setString(2,user);
		int rowsAffected = statement.executeUpdate();	
		return rowsAffected;


	}

}
//Sender  send the amount reciever recive the amount