package com.example.Home.Service.System.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Value("${MY_EMAIL_USERNAME}")
    private String senderEmail;

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String toEmail, String subject, String emailText){

        SimpleMailMessage mailMessage = new SimpleMailMessage();

        mailMessage.setFrom(senderEmail);
        mailMessage.setTo(toEmail);
        mailMessage.setSubject(subject);
        mailMessage.setText(emailText);

        mailSender.send(mailMessage);
    }
}
