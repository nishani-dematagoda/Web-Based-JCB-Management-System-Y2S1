package com.jcb.management.webbasedjcbmanagementsystem.controller;

import com.jcb.management.webbasedjcbmanagementsystem.model.Payment;
import com.jcb.management.webbasedjcbmanagementsystem.service.EmailService;
import com.jcb.management.webbasedjcbmanagementsystem.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private EmailService emailService;

    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @PostMapping
    public Payment createPayment(@RequestBody Payment payment) {
        return paymentService.savePayment(payment);
    }

    @PutMapping("/{id}")
    public Payment updatePayment(@PathVariable Long id, @RequestBody Payment payment) {
        payment.setId(id);
        return paymentService.savePayment(payment);
    }

    // Send Email Receipt Endpoint
    @PostMapping("/{id}/send-receipt")
    public ResponseEntity<?> sendReceipt(@PathVariable Long id) {
        Payment payment = paymentService.getPaymentById(id);
        if (payment != null) {
            // Update Status to COMPLETED when sending receipt
            payment.setStatus("COMPLETED");
            paymentService.savePayment(payment);

            // Trigger Email
            emailService.sendPaymentReceipt(
                    payment.getCustomerEmail(),
                    payment.getId(),
                    payment.getAmount(),
                    "COMPLETED"
            );
            return ResponseEntity.ok("Receipt Email Sent Successfully to " + payment.getCustomerEmail());
        }
        return ResponseEntity.badRequest().body("Payment Record Not Found");
    }

    @DeleteMapping("/{id}")
    public void deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
    }
}