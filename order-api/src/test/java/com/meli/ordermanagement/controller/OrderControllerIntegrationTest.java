package com.meli.ordermanagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.meli.ordermanagement.model.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test") // Use the 'test' profile for our tests
class OrderControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc; // A tool to simulate HTTP requests

    @Autowired
    private ObjectMapper objectMapper; // A tool to convert Java objects to JSON

    @Test
    void whenPostOrder_thenCreateOrder() throws Exception {
        // Arrange
        Order newOrder = new Order();
        newOrder.setCustomerName("Integration Test Customer");
        newOrder.setStatus("PENDING");
        newOrder.setTotalAmount(99.99);

        // Act & Assert
        mockMvc.perform(post("/api/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newOrder)))
                .andExpect(status().isCreated()) // Expect HTTP 201
                .andExpect(jsonPath("$.id").exists()) // Expect the response to have an ID
                .andExpect(jsonPath("$.customerName").value("Integration Test Customer"));
    }
}