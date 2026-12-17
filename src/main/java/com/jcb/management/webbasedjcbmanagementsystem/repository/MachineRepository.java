package com.jcb.management.webbasedjcbmanagementsystem.repository;

import com.jcb.management.webbasedjcbmanagementsystem.model.Machine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MachineRepository extends JpaRepository<Machine, Long> {
}