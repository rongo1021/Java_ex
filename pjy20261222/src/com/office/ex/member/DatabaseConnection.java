package com.office.ex.member;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection implements IDatabaseConnection {

	public Connection getConnetction() {
		
		Connection connection = null;
		
		try {
			
			connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
		} catch (Exception e) {
			
			e.printStackTrace();
			
		}
		
		return connection;
		
	}
	
}
