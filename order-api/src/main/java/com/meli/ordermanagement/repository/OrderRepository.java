package com.meli.ordermanagement.repository;

import com.meli.ordermanagement.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Order entities.
 * Extends JpaRepository to provide standard CRUD operations.
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // JpaRepository provides methods like findAll(), findById(), save(), deleteById()
    // No need to write any code here for basic CRUD!
}