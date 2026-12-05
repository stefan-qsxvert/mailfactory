package org.mailfactory.app;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.AddressException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class MailMaker {
	String mailTo;
	
	public MailMaker(String mailTo) {
		this.mailTo = mailTo;
		System.out.println(mailTo);
	}
	
	
	public void createMail() throws AddressException, MessagingException, IOException {
		
		File brevopass = new File("/opt/mailfactory/brevopass");
		String mailpass = new String();

		if (brevopass.exists()) {
		  BufferedReader bufferedReader = new BufferedReader(new FileReader(brevopass));
		  mailpass = bufferedReader.readLine().toString();
		  bufferedReader.close();
		}else {
//			brevo.getParent().toString();
			brevopass.createNewFile();
		}
		
		File brevouser = new File("/opt/mailfactory/brevouser");
		String mailuser = new String();

		if (brevouser.exists()) {
		  BufferedReader bufferedReader = new BufferedReader(new FileReader(brevouser));
		  mailuser = bufferedReader.readLine().toString();
		  bufferedReader.close();
		}else {
//			brevo.getParent().toString();
			brevouser.createNewFile();
		}
		
  //================================================================================//
		
		Properties props = new Properties();
		props.put("mail.debug", "false");
		props.put("mail.smtp.host", "smtp-relay.brevo.com");
		props.put("mail.smtp.port", "587");
		props.put("mail.smtp.auth", "true");
		props.put("mail.smtp.starttls.enable", "true");
		
		//465 z mail.smtp.ssl.enable		
		
		Session session = Session.getInstance(props);
		
		MimeMessage msg = new MimeMessage(session);
		msg.setFrom(new InternetAddress("info@manester.org"));
		msg.setRecipients(Message.RecipientType.TO, mailTo);

        msg.setText("Hello, world!\n");
		
//		Transport.send(msg, mailuser, mailpass);
		
		System.out.println("Wysłano wiadomość");
		
		
	}

}
