package com.example.supplier.controller;

import com.example.supplier.service.DataSupplierService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SupplierController {
    
    private final DataSupplierService supplierService;
    
    public SupplierController(DataSupplierService supplierService) {
        this.supplierService = supplierService;
    }
    
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Long>> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("totalMessagesSupplied", supplierService.getMessageCount());
        stats.put("totalPageViewsSupplied", supplierService.getPageViewCount());
        return ResponseEntity.ok(stats);
    }
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("service", "supplier-service");
        return ResponseEntity.ok(health);
    }
}
