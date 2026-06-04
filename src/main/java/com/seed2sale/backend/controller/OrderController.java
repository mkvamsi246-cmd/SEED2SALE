package com.seed2sale.backend.controller;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.seed2sale.backend.dto.OrderRequestDTO;
import com.seed2sale.backend.entity.Customer;
import com.seed2sale.backend.entity.Order;
import com.seed2sale.backend.entity.OrderItem;
import com.seed2sale.backend.repository.CustomerRepository;
import com.seed2sale.backend.repository.OrderRepository;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequestDTO orderRequest) {
        try {
            logger.info("Received order creation request for customer: {}", orderRequest.getCustomerUsername());

            // Find the customer who is placing the order
            Customer customer = customerRepository.findByUsername(orderRequest.getCustomerUsername())
                .orElse(null);
            
            if (customer == null) {
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("message", "Invalid customer. Please log in again.");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
            }

            // Create a new Order entity to save to the database
            Order newOrder = new Order();
            newOrder.setName(orderRequest.getName());
            newOrder.setPhone(orderRequest.getPhone());
            newOrder.setAddress(orderRequest.getAddress());
            newOrder.setCustomer(customer); // Link the order to the customer
            customer.getOrders().add(newOrder); // Also add the order to the customer's list

            logger.debug("Processing cart items for new order.");
            // Process cart items and set the back-reference to the order
            if (orderRequest.getCart() != null && !orderRequest.getCart().isEmpty()) {
                for (OrderItem item : orderRequest.getCart()) {
                    // Ensure the order item is linked to this new order
                    item.setOrder(newOrder); // Set the back-reference
                    newOrder.getCart().add(item); // Add the item to the order's cart list
                    logger.trace("Added item {} to order cart.", item.getProduct());
                }
            } else {
                // This case should ideally be caught by the frontend, but good to have server-side validation
                logger.warn("Attempted to create an order with an empty cart for customer: {}", orderRequest.getCustomerUsername());
                Map<String, String> errorResponse = new HashMap<>();
                errorResponse.put("message", "Cannot place an order with an empty cart.");
                return ResponseEntity.badRequest().body(errorResponse);
            }
            logger.debug("Saving new order to repository.");

            Order savedOrder = orderRepository.save(newOrder);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);

        } catch (Exception e) {
            // Log the full stack trace for debugging on the server side
            e.printStackTrace();
            logger.error("Failed to create order for customer {}: {}", orderRequest.getCustomerUsername(), e.getMessage(), e);
            // Return a proper JSON error message to the frontend
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("message", "Failed to create order due to a server error. Please try again.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/customer/{username}")
    public ResponseEntity<List<Order>> getOrdersByCustomer(@PathVariable String username) {
        return customerRepository.findByUsername(username)
            .map(customer -> ResponseEntity.ok(customer.getOrders()))
            .orElse(ResponseEntity.ok(Collections.emptyList()));
    }
}