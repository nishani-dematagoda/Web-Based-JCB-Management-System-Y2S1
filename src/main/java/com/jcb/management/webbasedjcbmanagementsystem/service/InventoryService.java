package com.jcb.management.webbasedjcbmanagementsystem.service;

import com.jcb.management.webbasedjcbmanagementsystem.model.Inventory;
import com.jcb.management.webbasedjcbmanagementsystem.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    public Inventory saveInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    public Inventory updateInventory(Long id, Inventory details) {
        Inventory inv = inventoryRepository.findById(id).orElseThrow();
        inv.setItemName(details.getItemName());
        inv.setQuantity(details.getQuantity());
        inv.setUnitPrice(details.getUnitPrice());
        return inventoryRepository.save(inv);
    }

    public void deleteInventory(Long id) {
        inventoryRepository.deleteById(id);
    }
}