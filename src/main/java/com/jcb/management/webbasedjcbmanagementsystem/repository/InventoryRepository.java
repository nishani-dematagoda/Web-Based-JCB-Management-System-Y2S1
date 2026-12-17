package com.jcb.management.webbasedjcbmanagementsystem.repository;

import com.jcb.management.webbasedjcbmanagementsystem.model.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    // This custom query method helps find inventory items by their item name
    Optional<Inventory> findByItemName(String itemName);

}