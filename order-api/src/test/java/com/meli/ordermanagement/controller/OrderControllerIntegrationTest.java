package com.meli.ordermanagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meli.ordermanagement.model.Order;
import com.meli.ordermanagement.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Unit tests for the OrderController.
 * We use @WebMvcTest to test only the controller layer,
 * and @MockBean to provide a mock implementation of the OrderService.
 */
@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc; // For simulating HTTP requests

    @Autowired
    private ObjectMapper objectMapper; // For converting objects to/from JSON

    @MockBean
    private OrderService orderService; // Mocked service dependency

    private Order testOrder;

    @BeforeEach
    void setUp() {
        testOrder = new Order();
        testOrder.setId(1L);
        testOrder.setCustomerName("Test Customer");
        testOrder.setStatus("PENDING");
        testOrder.setTotalAmount(100.0);
        testOrder.setOrderDate(LocalDateTime.now());
    }

    @Test
    void createOrder_shouldReturnCreatedOrder() throws Exception {
        // Arrange
        Order orderToCreate = new Order();
        orderToCreate.setCustomerName("Test Customer");
        orderToCreate.setTotalAmount(100.0);

        when(orderService.createOrder(any(Order.class))).thenReturn(testOrder);

        // Act & Assert
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(orderToCreate)))
                .andExpect(status().isCreated()) // Expect HTTP 201
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.customerName", is("Test Customer")));
    }

    @Test
    void getAllOrders_shouldReturnListOfOrders() throws Exception {
        // Arrange
        when(orderService.getAllOrders()).thenReturn(List.of(testOrder));

        // Act & Assert
        mockMvc.perform(get("/api/orders"))
                .andExpect(status().isOk()) // Expect HTTP 200
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id", is(1)))
                .andExpect(jsonPath("$[0].customerName", is("Test Customer")));
    }

    @Test
    void getOrderById_whenOrderExists_shouldReturnOrder() throws Exception {
        // Arrange
        when(orderService.getOrderById(1L)).thenReturn(Optional.of(testOrder));

        // Act & Assert
        mockMvc.perform(get("/api/orders/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.customerName", is("Test Customer")));
    }

    @Test
    void getOrderById_whenOrderDoesNotExist_shouldReturnNotFound() throws Exception {
        // Arrange
        when(orderService.getOrderById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        mockMvc.perform(get("/api/orders/99"))
                .andExpect(status().isNotFound()); // Expect HTTP 404
    }

    @Test
    void updateOrder_whenOrderExists_shouldReturnUpdatedOrder() throws Exception {
        // Arrange
        Order orderDetails = new Order();
        orderDetails.setCustomerName("Updated Customer");
        orderDetails.setStatus("SHIPPED");

        when(orderService.updateOrder(eq(1L), any(Order.class))).thenReturn(testOrder);
        // We can just return testOrder, or a more specific updated one
        testOrder.setCustomerName("Updated Customer"); // Update it for the response check

        // Act & Assert
        mockMvc.perform(put("/api/orders/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(orderDetails)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.customerName", is("Updated Customer")));
    }

    @Test
    void updateOrder_whenOrderDoesNotExist_shouldReturnNotFound() throws Exception {
        // Arrange
        Order orderDetails = new Order();
        orderDetails.setCustomerName("Updated Customer");

        when(orderService.updateOrder(eq(99L), any(Order.class))).thenReturn(null);

        // Act & Assert
        mockMvc.perform(put("/api/orders/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(orderDetails)))
                .andExpect(status().isNotFound()); // Expect HTTP 404
    }

    @Test
    void deleteOrder_shouldReturnNoContent() throws Exception {
        // Arrange
        doNothing().when(orderService).deleteOrder(1L);

        // Act & Assert
        mockMvc.perform(delete("/api/orders/1"))
                .andExpect(status().isNoContent()); // Expect HTTP 204

        verify(orderService, times(1)).deleteOrder(1L);
    }
}