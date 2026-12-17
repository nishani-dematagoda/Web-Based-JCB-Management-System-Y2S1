package com.jcb.management.webbasedjcbmanagementsystem.service;

import com.jcb.management.webbasedjcbmanagementsystem.model.Machine;
import com.jcb.management.webbasedjcbmanagementsystem.repository.MachineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MachineService {

    @Autowired
    private MachineRepository machineRepository;

    // Add New Machine  (Admin)
    public Machine addMachine(Machine machine) {
        return machineRepository.save(machine);
    }

    // Get Machines List
    public List<Machine> getAllMachines() {
        return machineRepository.findAll();
    }

    // Finding a Machine by ID
    public Machine getMachineById(Long id) {
        return machineRepository.findById(id).orElse(null);
    }

    //update machine
    public Machine updateMachine(Long id, Machine machineDetails) {
        Machine existingMachine = machineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Machine not found with id: " + id));

        existingMachine.setModelName(machineDetails.getModelName());
        existingMachine.setStatus(machineDetails.getStatus());
        existingMachine.setHourlyRate(machineDetails.getHourlyRate());

        return machineRepository.save(existingMachine);
    }

    // Delete machine
    public void deleteMachine(Long id) {
        machineRepository.deleteById(id);
    }
}
