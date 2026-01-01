package com.creatio.crm.framework.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class DBUtil {
	
	static Properties prop = PropUtil.readData("Config.properties");
	
	//Common method to connect with the database and get the raw data in the form of ResultSet
	public static ResultSet executeQuery(String query) throws SQLException {
		ResultSet dataset = null;
		String url = prop.getProperty("DB_URL");
		String username = prop.getProperty("DB_USERNAME");
		String password = prop.getProperty("DB_PASSWORD");
		
		Connection connection = DriverManager.getConnection(url, username, password);
		dataset = connection.createStatement().executeQuery(query);
		
		return dataset;
	}

	
}
