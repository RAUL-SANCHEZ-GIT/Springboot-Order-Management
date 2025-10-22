package com.meli.ordermanagement.service;

import com.meli.ordermanagement.model.Order;
import com.meli.ordermanagement.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository; // We create a mock of the repository

    @InjectMocks
    private OrderService orderService; // An instance of our service, with the mock injected

    @Test
    void createOrder_shouldReturnSavedOrder() {
        // Arrange (Given)
        Order orderToSave = new Order();
        orderToSave.setCustomerName("Test Customer");

        Order savedOrder = new Order();
        savedOrder.setId(1L);
        savedOrder.setCustomerName("Test Customer");

        when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        // Act (When)
        Order result = orderService.createOrder(orderToSave);

        // Assert (Then)
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Test Customer", result.getCustomerName());
    }
}