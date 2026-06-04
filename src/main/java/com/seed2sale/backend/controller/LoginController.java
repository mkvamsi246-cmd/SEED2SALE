package com.seed2sale.backend.controller;

import com.seed2sale.backend.entity.Customer;
import com.seed2sale.backend.entity.Farmer;
import com.seed2sale.backend.repository.CustomerRepository;
import com.seed2sale.backend.dto.LoginRequest;
import com.seed2sale.backend.repository.FarmerRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/login")
public class LoginController {

    private final CustomerRepository customerRepository;
    private final FarmerRepository farmerRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginController(CustomerRepository customerRepository, FarmerRepository farmerRepository, PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.farmerRepository = farmerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/customer")
    public ResponseEntity<?> loginCustomer(@RequestBody LoginRequest loginRequest) {
        String identifier = loginRequest.getUsername(); // Can be username or email
        Optional<Customer> customerOptional = customerRepository.findByUsername(identifier);

        if (customerOptional.isEmpty()) {
            customerOptional = customerRepository.findByEmail(identifier);
        }

        if (customerOptional.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid username or password."));
        }

        Customer customer = customerOptional.get();
        if (passwordEncoder.matches(loginRequest.getPassword(), customer.getPassword())) {
            return ResponseEntity.ok(Map.of("message", "Login successful!"));
        } else {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid username or password."));
        }
    }

    @PostMapping("/farmer")
    public ResponseEntity<?> loginFarmer(@RequestBody LoginRequest loginRequest) {
        String identifier = loginRequest.getUsername(); // Can be username or email
        Optional<Farmer> farmerOptional = farmerRepository.findByUsername(identifier);

        if (farmerOptional.isEmpty()) {
            farmerOptional = farmerRepository.findByEmail(identifier);
        }

        if (farmerOptional.isEmpty()) {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid username or password."));
        }

        Farmer farmer = farmerOptional.get();
        if (passwordEncoder.matches(loginRequest.getPassword(), farmer.getPassword())) {
            return ResponseEntity.ok(Map.of("message", "Login successful!"));
        } else {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid username or password."));
        }
    }

    @PostMapping("/admin")
    public ResponseEntity<?> loginAdmin(@RequestBody LoginRequest loginRequest) {
        // WARNING: This is a simple, hardcoded login for demonstration.
        // For a production environment, use a secure way to manage admin users.
        final String ADMIN_USERNAME = "rayudu2106";
        final String ADMIN_PASSWORD = "manoj@2106";

        if (ADMIN_USERNAME.equals(loginRequest.getUsername()) && ADMIN_PASSWORD.equals(loginRequest.getPassword())) {
            return ResponseEntity.ok(Map.of("message", "Login successful!"));
        } else {
            return ResponseEntity.status(401).body(Map.of("message", "Invalid admin credentials."));
        }
    }
}