package edu.iuh.jobhunter.service;

import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final MailSender mailSender;

    public EmailService(MailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendSimpleEmail() {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("nguyentannghi5722@gmail.com");
        message.setSubject("Test Email");
        message.setText("This is a test email sent from Spring Boot application.");
        this.mailSender.send(message);
    }
}
