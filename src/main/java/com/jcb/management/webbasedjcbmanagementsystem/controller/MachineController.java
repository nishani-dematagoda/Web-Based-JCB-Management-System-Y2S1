package com.jcb.management.webbasedjcbmanagementsystem.controller;

import com.jcb.management.webbasedjcbmanagementsystem.model.Machine;
import com.jcb.management.webbasedjcbmanagementsystem.service.MachineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/machines")
@CrossOrigin(origins = "*")
public class MachineController {

    @Autowired
    private MachineService machineService;

    // Add Machine
    @PostMapping
    public Machine addMachine(@RequestBody Machine machine) {
        return machineService.addMachine(machine);
    }

    // Get All Machines
    @GetMapping
    public List<Machine> getAllMachines() {
        return machineService.getAllMachines();
    }

    // Get Machine by ID
    @GetMapping("/{id}")
    public Machine getMachineById(@PathVariable Long id) {
        return machineService.getMachineById(id);
    }

    // Update Machine 
    @PutMapping("/{id}")
    public Machine updateMachine(@PathVariable Long id, @RequestBody Machine machineDetails) {
        return machineService.updateMachine(id, machineDetails);
    }

    // Delete Machine
    @DeleteMapping("/{id}")
    public String deleteMachine(@PathVariable Long id) {
        machineService.deleteMachine(id);
        return "Machine deleted successfully!";
    }
}
