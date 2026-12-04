package org.mailfactory.bin;

import java.io.IOException;

import org.mailfactory.app.MailMaker;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.AddressException;

public class Run {
	
	public static void main(String[] args) throws AddressException, MessagingException, IOException {
		
		MailMaker mailMaker = new MailMaker();
		mailMaker.createMail();
		
		
	}

}
