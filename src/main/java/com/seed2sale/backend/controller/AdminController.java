package com.seed2sale.backend.controller;

import com.seed2sale.backend.repository.CustomerRepository;
import com.seed2sale.backend.repository.FarmerRepository;
import com.seed2sale.backend.repository.OrderRepository;
import com.seed2sale.backend.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final CustomerRepository customerRepository;
    private final FarmerRepository farmerRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public AdminController(CustomerRepository customerRepository, FarmerRepository farmerRepository, ProductRepository productRepository, OrderRepository orderRepository) {
        this.customerRepository = customerRepository;
        this.farmerRepository = farmerRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStats() {
        long customerCount = customerRepository.count();
        long farmerCount = farmerRepository.count();
        return ResponseEntity.ok(Map.of(
                "customerCount", customerCount,
                "farmerCount", farmerCount
        ));
    }

    @DeleteMapping("/clear-all-data")
    public ResponseEntity<?> clearAllData() {
        productRepository.deleteAll();
        customerRepository.deleteAll();
        farmerRepository.deleteAll();
        orderRepository.deleteAll();
        return ResponseEntity.ok(Map.of("message", "All site data has been cleared."));
    }
}