package com.jcb.management.webbasedjcbmanagementsystem.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    private String password;

    private String role; // CUSTOMER, OPERATIONS_MANAGER, MAINTENANCE_SUPERVISOR, OPERATOR, FINANCE_OFFICER

    private String phone;
}