package com.vcube.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
	
	Connection con = null;

	public Connection getConnection() {

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch723", "root", "root");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(e.toString());
		}
		return con;
	}
	
	
}
