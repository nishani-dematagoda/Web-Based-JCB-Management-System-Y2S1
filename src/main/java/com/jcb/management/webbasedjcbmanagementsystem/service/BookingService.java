package com.jcb.management.webbasedjcbmanagementsystem.service;

import com.jcb.management.webbasedjcbmanagementsystem.model.Booking;
import com.jcb.management.webbasedjcbmanagementsystem.model.Machine;
import com.jcb.management.webbasedjcbmanagementsystem.model.Payment;
import com.jcb.management.webbasedjcbmanagementsystem.model.User;
import com.jcb.management.webbasedjcbmanagementsystem.repository.BookingRepository;
import com.jcb.management.webbasedjcbmanagementsystem.repository.MachineRepository;
import com.jcb.management.webbasedjcbmanagementsystem.repository.PaymentRepository;
import com.jcb.management.webbasedjcbmanagementsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private MachineRepository machineRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking createBooking(Booking booking) {
        // Machine check
        if (booking.getMachine() != null && booking.getMachine().getId() != null) {
            Machine m = machineRepository.findById(booking.getMachine().getId()).orElse(null);
            booking.setMachine(m);
        }

        // Database user_id NOT NULL constraint solve user assign
        if (booking.getUser() == null || booking.getUser().getId() == null) {
            List<User> users = userRepository.findAll();
            if (!users.isEmpty()) {
                booking.setUser(users.get(0));
            }
        }

        Booking savedBooking = bookingRepository.save(booking);

        // Auto Save Record to Payments Table
        try {
            Payment payment = new Payment();
            payment.setBooking(savedBooking);
            payment.setCustomerEmail(savedBooking.getCustomerEmail());
            payment.setAmount(savedBooking.getTotalPrice() != null ? savedBooking.getTotalPrice() : 0.0);
            payment.setPaymentMethod("PENDING / CASH");
            payment.setStatus("PENDING");
            payment.setPaymentDate("2026-09-14");
            paymentRepository.save(payment);
        } catch (Exception e) {
            System.err.println("Notice: Payment auto-record creation skipped - " + e.getMessage());
        }

        return savedBooking;
    }

    // Update function for Admin Panel CRUD
    public Booking updateBooking(Long id, Booking details) {
        Booking b = bookingRepository.findById(id).orElseThrow();
        b.setCustomerEmail(details.getCustomerEmail());

        if (details.getMachine() != null && details.getMachine().getId() != null) {
            Machine m = machineRepository.findById(details.getMachine().getId()).orElse(null);
            b.setMachine(m);
        }

        b.setStartDate(details.getStartDate());
        b.setEndDate(details.getEndDate());
        b.setTotalPrice(details.getTotalPrice());

        if (details.getStatus() != null) {
            b.setStatus(details.getStatus());
        }

        return bookingRepository.save(b);
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}