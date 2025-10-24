package com.task.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionProvider {

	private static String drivername = "oracle.jdbc.driver.OracleDriver";
	private static String url = "jdbc:oracle:thin:@localhost:1521:orcl";
	private static String username = "maahiadvjava";
	private static String password = "1234";
	private static Connection con;
	
	private ConnectionProvider()
	{
		
	}
	
	public static Connection getConnection() {
		if(con == null) {
			try {
				Class.forName(drivername);
				con = DriverManager.getConnection(url,username,password);
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) { 
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		return con;
	}
}
