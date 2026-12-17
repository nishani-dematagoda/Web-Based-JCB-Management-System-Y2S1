package com.jcb.management.webbasedjcbmanagementsystem.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "operators")
@Data
public class Operator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String contactNumber;
    private String licenseNumber;

    // Direct relationship with Machine
    @ManyToOne
    @JoinColumn(name = "machine_id")
    private Machine machine;

    public Operator() {}

    public Operator(String name, String contactNumber, String licenseNumber, Machine machine) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.licenseNumber = licenseNumber;
        this.machine = machine;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }

    public Machine getMachine() { return machine; }
    public void setMachine(Machine machine) { this.machine = machine; }
}