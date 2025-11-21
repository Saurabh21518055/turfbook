package com.turfbook.util;


import org.springframework.beans.factory.annotation.Autowired; // For dependency injection of the mail sender
import org.springframework.beans.factory.annotation.Value; // For reading property values from application.properties
import org.springframework.mail.SimpleMailMessage; // Class for creating simple plain-text email messages
import org.springframework.mail.javamail.JavaMailSender; // Interface used by Spring to send emails
import org.springframework.stereotype.Service; // Marks this class as a Spring-managed service component

/**
 * Service for sending emails via SMTP.
 * Uses Spring's JavaMailSender configured in application.properties.
 */
@Service // Marks this class as a Spring service so it can be injected into other components
public class EmailService {

    @Autowired // Injects the JavaMailSender bean configured in the Spring context
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}") // Injects the sender email address from application.properties
    private String senderEmail; // Holds the sender’s email ID

    /**
     * Sends a welcome email after successful registration.
     */
    public void sendWelcomeEmail(String toEmail, String fullName) {
        // Create a simple text-based email message
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail); // Set the sender's email address
        message.setTo(toEmail); // Set the recipient's email address
        message.setSubject("Welcome to TurfBooking!"); // Set the email subject
        message.setText("Hello " + fullName + ",\n\nThank you for registering with TurfBooking.\n\nRegards,\nTurfBooking Team"); // Set the email body content
        mailSender.send(message); // Send the email using the mail sender
    }
    
    /**
     * Sends an email notifying the turf owner that their registration is pending admin approval.
     */
    public void sendPendingApprovalEmail(String toEmail, String fullName) {
        // Create a simple text-based email message
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail); // Set sender email
        message.setTo(toEmail); // Set recipient email
        message.setSubject("Turf Registration - Pending Admin Approval"); // Set subject line
        message.setText(
                "Hello " + fullName + ",\n\n" +
                "Thank you for registering your turf on TurfBooking! 🎉\n\n" +
                "Your registration details have been received and are currently under review by our admin team.\n" +
                "Once your account is approved, you will receive a confirmation email and your turf will be visible to players.\n\n" +
                "Regards,\n" +
                "TurfBooking Admin Team"
        );

        mailSender.send(message); // Send the email
    }

    /**
     * Sends an email notifying the turf owner that their registration has been approved.
     */
    public void sendApprovalEmail(String toEmail, String fullName) {
        // Create a simple text-based email message
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail); // Set sender email
        message.setTo(toEmail); // Set recipient email
        message.setSubject("🎉 Turf Approved - TurfBooking"); // Set subject line
        message.setText(
            "Hello " + fullName + ",\n\n" +
            "Your turf registration has been approved by the admin!\n" +
            "Your turf is now visible to players and available for bookings.\n\n" +
            "Best wishes,\n" +
            "TurfBooking Team"
        );
        mailSender.send(message); // Send the approval email
    }

    public void sendEmail(String to, String subject, String body) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail); // Set sender email
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }
}
