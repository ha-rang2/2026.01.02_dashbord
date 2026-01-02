package com.mbc.pro.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	public static void initConnection() {
		try {
			// Driver 가 있는지 확인
			Class.forName("org.postgresql.Driver");
			System.out.println("Driver Loading Success");
		} catch (ClassNotFoundException e) {			
			e.printStackTrace();
		}
	}
	
	public static Connection getConnection() {
		Connection conn = null;		
		try {
			conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/mydb", "postgres", "1234");
			System.out.println("PostgreSQL Connection Success");			
		} catch (SQLException e) {			 
			e.printStackTrace();
		}
		return conn;
	}	
}



