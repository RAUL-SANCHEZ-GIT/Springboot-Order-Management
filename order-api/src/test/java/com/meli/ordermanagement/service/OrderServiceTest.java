package com.meli.ordermanagement.service;

import com.meli.ordermanagement.model.Order;
import com.meli.ordermanagement.repository.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.EmptyResultDataAccessException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository; // We create a mock of the repository

    @InjectMocks
    private OrderService orderService; // An instance of our service, with the mock injected

    private Order testOrder;

    @BeforeEach
    void setUp() {
        // Create a reusable test order object
        testOrder = new Order();
        testOrder.setId(1L);
        testOrder.setCustomerName("Test Customer");
        testOrder.setStatus("PENDING");
        testOrder.setTotalAmount(100.0);
        testOrder.setOrderDate(LocalDateTime.now());
    }

    @Test
    void createOrder_shouldSetDateAndReturnSavedOrder() {
        // Arrange (Given)
        Order orderToSave = new Order();
        orderToSave.setCustomerName("Test Customer");

        // When repository.save is called, return our testOrder
        when(orderRepository.save(any(Order.class))).thenReturn(testOrder);

        // Act (When)
        Order result = orderService.createOrder(orderToSave);

        // Assert (Then)
        assertNotNull(result);
        assertNotNull(result.getOrderDate()); // Verify the date was set
        assertEquals(1L, result.getId());
        assertEquals("Test Customer", result.getCustomerName());
        verify(orderRepository, times(1)).save(any(Order.class)); // Verify save was called once
    }

    @Test
    void getAllOrders_shouldReturnListOfOrders() {
        // Arrange
        when(orderRepository.findAll()).thenReturn(List.of(testOrder));

        // Act
        List<Order> results = orderService.getAllOrders();

        // Assert
        assertNotNull(results);
        assertEquals(1, results.size());
        assertEquals("Test Customer", results.get(0).getCustomerName());
        verify(orderRepository, times(1)).findAll();
    }

    @Test
    void getOrderById_whenOrderExists_shouldReturnOrder() {
        // Arrange
        when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));

        // Act
        Optional<Order> result = orderService.getOrderById(1L);

        // Assert
        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
        verify(orderRepository, times(1)).findById(1L);
    }

    @Test
    void getOrderById_whenOrderDoesNotExist_shouldReturnEmptyOptional() {
        // Arrange
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Optional<Order> result = orderService.getOrderById(99L);

        // Assert
        assertFalse(result.isPresent());
        verify(orderRepository, times(1)).findById(99L);
    }

    @Test
    void updateOrder_whenOrderExists_shouldReturnUpdatedOrder() {
        // Arrange
        Order orderDetails = new Order();
        orderDetails.setCustomerName("Updated Customer");
        orderDetails.setStatus("SHIPPED");

        // Mock the findById to return the existing order
        when(orderRepository.findById(1L)).thenReturn(Optional.of(testOrder));

        // Mock the save operation
        Order updatedOrder = new Order();
        updatedOrder.setId(1L);
        updatedOrder.setCustomerName("Updated Customer");
        updatedOrder.setStatus("SHIPPED");
        updatedOrder.setTotalAmount(100.0); // Should retain old amount
        updatedOrder.setOrderDate(testOrder.getOrderDate()); // Should retain old date

        when(orderRepository.save(any(Order.class))).thenReturn(updatedOrder);

        // Act
        Order result = orderService.updateOrder(1L, orderDetails);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Updated Customer", result.getCustomerName());
        assertEquals("SHIPPED", result.getStatus());
        verify(orderRepository, times(1)).findById(1L);
        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    void updateOrder_whenOrderDoesNotExist_shouldReturnNull() {
        // Arrange
        Order orderDetails = new Order();
        orderDetails.setCustomerName("Updated Customer");

        // Mock findById to return empty
        when(orderRepository.findById(99L)).thenReturn(Optional.empty());

        // Act
        Order result = orderService.updateOrder(99L, orderDetails);

        // Assert
        assertNull(result);
        verify(orderRepository, times(1)).findById(99L);
        verify(orderRepository, never()).save(any(Order.class)); // Verify save was NOT called
    }

    @Test
    void deleteOrder_whenOrderExists_shouldCallDeleteById() {
        // Arrange
        // We don't need to mock deleteById, it's a void method.
        // We just want to verify it's called.
        // We can use doNothing() for clarity.
        doNothing().when(orderRepository).deleteById(1L);

        // Act
        orderService.deleteOrder(1L);

        // Assert
        verify(orderRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteOrder_whenOrderDoesNotExist_shouldThrowException() {
        // Arrange
        // Mock the behavior of deleteById when an ID doesn't exist
        doThrow(new EmptyResultDataAccessException(1)).when(orderRepository).deleteById(99L);

        // Act & Assert
        assertThrows(EmptyResultDataAccessException.class, () -> {
            orderService.deleteOrder(99L);
        });

        verify(orderRepository, times(1)).deleteById(99L);
    }
}