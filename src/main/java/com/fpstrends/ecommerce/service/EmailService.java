package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.model.Order;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Async
    public void sendOrderConfirmation(String toEmail, Order order) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);
            message.setSubject("Order Confirmation - Order #" + order.getId());
            message.setText("Dear Customer,\n\n" + "Thank you for your order! Here are the details:\n\n" + "Order ID: " + order.getId() + "\n" + "Total Amount: $" + order.getTotalAmount() + "\n" + "Status: " + order.getStatus() + "\n\n" + "We will notify you when your order is shipped.\n\n" + "Best Regards,\n" + "E-Commerce Team");

            mailSender.send(message);
            System.out.println("Order confirmation email sent to " + toEmail);
        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
}
