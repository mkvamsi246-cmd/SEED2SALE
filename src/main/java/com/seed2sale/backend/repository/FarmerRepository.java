package com.seed2sale.backend.repository;

import com.seed2sale.backend.entity.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {

    // Custom query method to find a Farmer by username
    Optional<Farmer> findByUsername(String username);

    Optional<Farmer> findByEmail(String email);

    long count();
}