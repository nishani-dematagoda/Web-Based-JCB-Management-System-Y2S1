package com.jcb.management.webbasedjcbmanagementsystem.controller;

import com.jcb.management.webbasedjcbmanagementsystem.model.Operator;
import com.jcb.management.webbasedjcbmanagementsystem.service.OperatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/operators")
@CrossOrigin(origins = "*")
public class OperatorController {

    @Autowired
    private OperatorService operatorService;

    @PostMapping
    public Operator addOperator(@RequestBody Operator operator) {
        return operatorService.addOperator(operator);
    }

    @GetMapping
    public List<Operator> getAllOperators() {
        return operatorService.getAllOperators();
    }

    @PutMapping("/{id}")
    public Operator updateOperator(@PathVariable Long id, @RequestBody Operator operator) {
        return operatorService.updateOperator(id, operator);
    }

    @DeleteMapping("/{id}")
    public String deleteOperator(@PathVariable Long id) {
        operatorService.deleteOperator(id);
        return "Operator deleted successfully!";
    }
}