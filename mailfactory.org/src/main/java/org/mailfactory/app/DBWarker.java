package org.mailfactory.app;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DBWarker {
	
	private String query;
	
	public Connection connect() throws SQLException, IOException {
		
		File dbpassfile = new File("/opt/mailfactory/dbpass");
		String dbpass = new String();

		if (dbpassfile.exists()) {
		  BufferedReader bufferedReader = new BufferedReader(new FileReader(dbpassfile));
		  dbpass = bufferedReader.readLine().toString();
		  bufferedReader.close();
		}else {
//			brevo.getParent().toString();
			dbpassfile.createNewFile();
		}
		
		File dbuserfile = new File("/opt/mailfactory/dbuser");
		String dbuser = new String();

		if (dbuserfile.exists()) {
		  BufferedReader bufferedReader = new BufferedReader(new FileReader(dbuserfile));
		  dbuser = bufferedReader.readLine().toString();
		  bufferedReader.close();
		}else {
//			brevo.getParent().toString();
			dbuserfile.createNewFile();
		}
		
		File dburlfile = new File("/opt/mailfactory/dburlfile");
		String dburl = new String();

		if (dburlfile.exists()) {
		  BufferedReader bufferedReader = new BufferedReader(new FileReader(dburlfile));
		  dburl = bufferedReader.readLine().toString();
		  bufferedReader.close();
		}else {
//			brevo.getParent().toString();
			dburlfile.createNewFile();
		}
		
  //================================================================================//
		
		String url = dburl;
		Properties props = new Properties();
		props.setProperty("user", dbuser);
		props.setProperty("password", dbpass);
		props.setProperty("ssl", "false");
		
		Connection conn = DriverManager.getConnection(url, props);
		
		return conn;
	}
	
	public ResultSet result(Connection conn) throws SQLException {
		
		Statement statement = conn.createStatement();
		ResultSet result = statement.executeQuery(query);
		
		return result;
	}

	public String getQuery() {
		return query;
	}

	public void setQuery(String query) {
		this.query = query;
	}

	
}
