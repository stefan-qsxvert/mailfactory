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
		
//		MailMaker mailMaker = new MailMaker();
		//mailMaker.createMail();
		
		DBWarker dbWarker = new DBWarker();
		dbWarker.setQuery("select * from i000");
		
		Connection conn = dbWarker.connect();
		System.out.println("DB Connected: " + !conn.isClosed());
		ResultSet rs = dbWarker.result(conn);
		
		while (rs.next()) {
			MailMaker mailMaker = new  MailMaker(rs.getString(2));
			mailMaker.createMail();
		}

//		for (int i = 0; i <= 500000; i++) {
//			MailMaker mailMaker = new  MailMaker("info@manester.org");
//			mailMaker.createMail();
//			System.out.print(i + ": ");
//		}
		
		conn.close();	
		System.out.println("DB Connected: " + !conn.isClosed());
	}

}
