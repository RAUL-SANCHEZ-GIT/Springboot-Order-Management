package com.meli.ordermanagement.service;

import com.meli.ordermanagement.model.Order;
import com.meli.ordermanagement.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service layer containing business logic for managing orders.
 */
@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    /**
     * Retrieves all orders from the database.
     * @return A list of all orders.
     */
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    /**
     * Retrieves a single order by its ID.
     * @param id The ID of the order to retrieve.
     * @return An Optional containing the order if found, or empty if not.
     */
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    /**
     * Creates and saves a new order.
     * @param order The order object to be created.
     * @return The saved order with its new ID.
     */
    public Order createOrder(Order order) {
        order.setOrderDate(LocalDateTime.now()); // Set the current date and time
        return orderRepository.save(order);
    }

    /**
     * Updates an existing order.
     * @param id The ID of the order to update.
     * @param orderDetails The new details for the order.
     * @return The updated order, or null if the order was not found.
     */
    public Order updateOrder(Long id, Order orderDetails) {
        Optional<Order> optionalOrder = orderRepository.findById(id);
        if (optionalOrder.isPresent()) {
            Order existingOrder = optionalOrder.get();
            existingOrder.setCustomerName(orderDetails.getCustomerName());
            existingOrder.setStatus(orderDetails.getStatus());
            existingOrder.setTotalAmount(orderDetails.getTotalAmount());
            return orderRepository.save(existingOrder);
        }
        return null; // Or throw an exception
    }

    /**
     * Deletes an order by its ID.
     * @param id The ID of the order to delete.
     */
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}