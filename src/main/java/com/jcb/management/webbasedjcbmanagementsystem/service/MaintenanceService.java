package com.jcb.management.webbasedjcbmanagementsystem.service;

import com.jcb.management.webbasedjcbmanagementsystem.model.Inventory;
import com.jcb.management.webbasedjcbmanagementsystem.model.Maintenance;
import com.jcb.management.webbasedjcbmanagementsystem.repository.InventoryRepository;
import com.jcb.management.webbasedjcbmanagementsystem.repository.MaintenanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MaintenanceService {

    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    public List<Maintenance> getAllMaintenances() {
        return maintenanceRepository.findAll();
    }

    public Maintenance saveMaintenance(Maintenance maintenance) {
        if (maintenance.getTaskStatus() == null || maintenance.getTaskStatus().isEmpty()) {
            maintenance.setTaskStatus("IN_PROGRESS");
        }
        return maintenanceRepository.save(maintenance);
    }

    public Maintenance updateMaintenance(Long id, Maintenance details) {
        Maintenance m = maintenanceRepository.findById(id).orElseThrow();
        m.setMachine(details.getMachine());
        m.setDescription(details.getDescription());
        m.setCost(details.getCost());
        if (details.getTaskStatus() != null) {
            m.setTaskStatus(details.getTaskStatus());
        }
        if (details.getMaintenanceDate() != null) {
            m.setMaintenanceDate(details.getMaintenanceDate());
        }
        return maintenanceRepository.save(m);
    }

    public boolean approvePartRequest(Long id) {
        Optional<Maintenance> maintOpt = maintenanceRepository.findById(id);
        if (maintOpt.isPresent()) {
            Maintenance m = maintOpt.get();
            m.setPartStatus("APPROVED");
            if (m.getRequestedPart() != null) {
                Optional<Inventory> invOpt = inventoryRepository.findByItemName(m.getRequestedPart());
                if (invOpt.isPresent()) {
                    Inventory inv = invOpt.get();
                    int qty = (m.getPartQty() != null) ? m.getPartQty() : 1;
                    int currentQty = (inv.getQuantity() != null) ? inv.getQuantity() : 0;
                    inv.setQuantity(Math.max(0, currentQty - qty));
                    inventoryRepository.save(inv);
                }
            }
            maintenanceRepository.save(m);
            return true;
        }
        return false;
    }

    public void deleteMaintenance(Long id) {
        maintenanceRepository.deleteById(id);
    }
}