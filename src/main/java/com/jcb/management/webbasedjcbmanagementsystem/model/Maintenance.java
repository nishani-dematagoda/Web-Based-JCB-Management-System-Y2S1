package com.jcb.management.webbasedjcbmanagementsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "maintenances")
public class Maintenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "machine_id")
    private Machine machine;

    private String description;
    private String maintenanceDate;
    private Double cost;
    private String taskStatus = "IN_PROGRESS"; // Default to IN_PROGRESS

    private String requestedPart;
    private Integer partQty = 1;
    private String partStatus = "PENDING";

    public Maintenance() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Machine getMachine() { return machine; }
    public void setMachine(Machine machine) { this.machine = machine; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getMaintenanceDate() { return maintenanceDate; }
    public void setMaintenanceDate(String maintenanceDate) { this.maintenanceDate = maintenanceDate; }

    public Double getCost() { return cost; }
    public void setCost(Double cost) { this.cost = cost; }

    public String getTaskStatus() { return taskStatus; }
    public void setTaskStatus(String taskStatus) { this.taskStatus = taskStatus; }

    public String getRequestedPart() { return requestedPart; }
    public void setRequestedPart(String requestedPart) { this.requestedPart = requestedPart; }

    public Integer getPartQty() { return partQty; }
    public void setPartQty(Integer partQty) { this.partQty = partQty; }

    public String getPartStatus() { return partStatus; }
    public void setPartStatus(String partStatus) { this.partStatus = partStatus; }
}