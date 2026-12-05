package org.mailfactory.bin;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.mailfactory.app.DBWarker;
import org.mailfactory.app.MailMaker;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.AddressException;

public class Run {
	
	public static void main(String[] args) throws AddressException, MessagingException, IOException, SQLException {
		
		MailMaker mailMaker = new MailMaker();
		//mailMaker.createMail();
		
		DBWarker dbWarker = new DBWarker();
		dbWarker.setQuery("select * from i000");
		
		Connection conn = dbWarker.connect();
		System.out.println("DB Connected: " + !conn.isClosed());
		ResultSet rs = dbWarker.result(conn);
		
		while (rs.next()) {
			System.out.println(rs.getString(1) + " " + rs.getString(2));
		}
		
		conn.close();	
		System.out.println("DB Connected: " + !conn.isClosed());
	}

}
