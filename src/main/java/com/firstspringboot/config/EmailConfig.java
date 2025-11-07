package com.firstspringboot.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailConfig {
	
	@Value("${spring.mail.username}")
	private String from;
	
	@Autowired
	JavaMailSender javaMailSender;

	public void sendTextAsAResponse(String to,String subject,String text)
	{
//		it is used to make mail structure
		SimpleMailMessage smm=new SimpleMailMessage();
		smm.setFrom(from);
		smm.setTo(to);
		smm.setSubject(subject);
		smm.setText(text);
//		send() is used to send the mails from this application to the client.
		javaMailSender.send(smm);
	}
}
