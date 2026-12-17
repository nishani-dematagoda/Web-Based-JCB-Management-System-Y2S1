package com.jcb.management.webbasedjcbmanagementsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired(required = false)
    private JavaMailSender mailSender;

    public void sendPaymentReceipt(String toEmail, Long paymentId, Double amount, String status) {
        String subject = "Official Payment Receipt - JCB Hire Fleet System";
        String body = "Dear Customer,\n\n" +
                "Thank you for choosing JCB Hire Service!\n\n" +
                "Here are your payment transaction details:\n" +
                "--------------------------------------------------\n" +
                "Payment Reference ID : #" + paymentId + "\n" +
                "Total Amount Paid    : LKR " + amount + "\n" +
                "Transaction Status   : " + status + "\n" +
                "Date                 : 2026-09-14\n" +
                "--------------------------------------------------\n\n" +
                "If you have any questions, please contact our support team.\n\n" +
                "Best Regards,\n" +
                "JCB Hire Management Team";

        try {
            if (mailSender != null) {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setTo(toEmail);
                message.setSubject(subject);
                message.setText(body);
                mailSender.send(message);
                System.out.println("Email successfully sent to: " + toEmail);
            } else {
                System.out.println("MailSender not fully configured. Receipt logged for: " + toEmail);
            }
        } catch (Exception e) {
            System.err.println("Email notice: " + e.getMessage());
        }
    }
}