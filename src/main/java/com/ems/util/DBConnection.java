package com.ems.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getConnection() {

		Connection con = null;

		try {

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ems_db", "root", "Aryan@1234");

			System.out.println("Database Connected Successfully!");

		} catch (Exception e) {

			System.out.println(e.getMessage());
		}

		return con;
	}
}
