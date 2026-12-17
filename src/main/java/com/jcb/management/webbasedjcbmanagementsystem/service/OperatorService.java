package com.jcb.management.webbasedjcbmanagementsystem.service;

import com.jcb.management.webbasedjcbmanagementsystem.model.Operator;
import com.jcb.management.webbasedjcbmanagementsystem.repository.OperatorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperatorService {

    @Autowired
    private OperatorRepository operatorRepository;

    //Add new operator
    public Operator addOperator(Operator operator) {
        return operatorRepository.save(operator);
    }

    //Get all operator List
    public List<Operator> getAllOperators() {
        return operatorRepository.findAll();
    }

    //Update operator
    public Operator updateOperator(Long id, Operator details) {
        Operator existing = operatorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Operator not found: " + id));

        existing.setName(details.getName());
        existing.setContactNumber(details.getContactNumber());
        existing.setLicenseNumber(details.getLicenseNumber());
        if (details.getMachine() != null) {
            existing.setMachine(details.getMachine());
        }

        return operatorRepository.save(existing);
    }

    //Delter operator
    public void deleteOperator(Long id) {
        operatorRepository.deleteById(id);
    }
}
