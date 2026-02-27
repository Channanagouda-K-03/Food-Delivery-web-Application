package com.fdap.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Connections {
	private static String url="jdbc:mysql://localhost:3306/Food_Delivery_Application";
	private static String userName="root";
	private static String password="root";
	private static Connection connection;
	
	public static Connection getConnection(){
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connection=DriverManager.getConnection(url,userName,password);
			System.out.println("Connection Successful");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return connection;
	}
}
