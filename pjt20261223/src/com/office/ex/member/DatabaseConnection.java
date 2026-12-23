package com.office.ex.member;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection implements IDatabaseConnection {

	public Connection getConnection() {
			
			Connection connection = null;
			
			try {
				
				Class.forName(DRIVER);
				connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
				
			} catch (Exception e) {
				
				e.printStackTrace();
				
			}
			
			return connection;
			
	}
	
}
