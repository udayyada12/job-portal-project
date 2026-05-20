package com.jobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendApplicationStatusUpdate(String to, String studentName, String jobTitle, String companyName, String status) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Application Status Update - " + jobTitle);
        
        String body = "Dear " + studentName + ",\n\n"
                    + "Your application for the position of '" + jobTitle + "' at " + companyName + " has been " + status + ".\n\n"
                    + "Best regards,\n"
                    + "Job Portal Team";
        message.setText(body);
        
        try {
            mailSender.send(message);
        } catch (Exception e) {
            // Log the error but don't fail the application update
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
}
