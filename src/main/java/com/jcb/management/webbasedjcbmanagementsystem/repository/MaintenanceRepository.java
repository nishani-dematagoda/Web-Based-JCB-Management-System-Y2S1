package com.jcb.management.webbasedjcbmanagementsystem.repository;

import com.jcb.management.webbasedjcbmanagementsystem.model.Maintenance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceRepository extends JpaRepository<Maintenance, Long> {
}
