package com.abs.www.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	private  final JavaMailSender  jms;
	@Value("${spring.mail.username}")
	private String fromEmail;
	public EmailService(JavaMailSender jms) {
		this.jms = jms;
	}
	public void sendEmail(String to,String subject,String body) {
		SimpleMailMessage msg=new SimpleMailMessage();
		msg.setTo(to);
		msg.setSubject(subject);
		msg.setText(body);
		msg.setFrom(fromEmail);
		jms.send(msg);
	}
}
