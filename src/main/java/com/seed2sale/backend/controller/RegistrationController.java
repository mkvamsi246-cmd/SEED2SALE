package com.seed2sale.backend.controller;

import com.seed2sale.backend.entity.Customer;
import com.seed2sale.backend.entity.Farmer;
import com.seed2sale.backend.repository.CustomerRepository;
import com.seed2sale.backend.repository.FarmerRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/register")
public class RegistrationController {

    private final CustomerRepository customerRepository;
    private final FarmerRepository farmerRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationController(CustomerRepository customerRepository, FarmerRepository farmerRepository, PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.farmerRepository = farmerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/customer")
    public ResponseEntity<?> registerCustomer(@RequestBody Customer customer) {
        try {
            if (customerRepository.findByUsername(customer.getUsername()).isPresent()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Username is already taken."));
            }
            if (customer.getEmail() != null && customerRepository.findByEmail(customer.getEmail()).isPresent()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Email is already registered."));
            }
            // Hash the password before saving
            customer.setPassword(passwordEncoder.encode(customer.getPassword()));
            customerRepository.save(customer); // <-- This line was missing
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(Map.of("message", "Customer registered successfully!"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Registration failed: " + e.getMessage()));
        }
    }

    @PostMapping("/farmer")
    public ResponseEntity<?> registerFarmer(@RequestBody Farmer farmer) {
        try {
            if (farmerRepository.findByUsername(farmer.getUsername()).isPresent()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Username is already taken."));
            }
            if (farmer.getEmail() != null && farmerRepository.findByEmail(farmer.getEmail()).isPresent()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Email is already registered."));
            }
            // Hash the password before saving
            farmer.setPassword(passwordEncoder.encode(farmer.getPassword()));
            farmerRepository.save(farmer); // <-- This line was missing
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message", "Farmer account created successfully! You can now login."));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message", "Registration failed: " + e.getMessage()));
        }
    }
}