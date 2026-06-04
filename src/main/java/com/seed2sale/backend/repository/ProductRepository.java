package com.seed2sale.backend.repository;

import com.seed2sale.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Spring Data JPA provides findAll(), findById(), save(), deleteById(), etc. automatically
}