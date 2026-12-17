package com.jcb.management.webbasedjcbmanagementsystem.repository;

import com.jcb.management.webbasedjcbmanagementsystem.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
