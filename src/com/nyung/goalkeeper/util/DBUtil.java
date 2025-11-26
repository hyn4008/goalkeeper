package com.nyung.goalkeeper.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DBUtil {

	public static Connection connectDB() {
		Connection conn = null;
		Properties pro = new Properties();
		String path = "OracleDB.properties";
		InputStream is = DBUtil.class.getResourceAsStream(path);

		try {
			pro.load(is);
			String driver = pro.getProperty("driver");
			String url = pro.getProperty("url");
			String id = pro.getProperty("username");
			String password = pro.getProperty("password");

			Class.forName(driver);
			conn = DriverManager.getConnection(url, id, password);

		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		return conn;
	}
	
	public static void disconnectDB(Connection conn, Statement st, ResultSet rs) {
		try {
			if (rs != null)
				rs.close();
			if (st != null)
				st.close();
			if (conn != null)
				conn.close();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
