package com.iut.bordeaux.courses.checkpoint5_controller;

import com.iut.bordeaux.courses.checkpoint5_controller.domain.Order;
import com.iut.bordeaux.courses.checkpoint5_controller.domain.OrderService;
import com.iut.bordeaux.courses.checkpoint5_controller.transport.OrderController;
import com.iut.bordeaux.courses.checkpoint5_controller.transport.OrderRequestDTO;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import tools.jackson.databind.ObjectMapper;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private OrderService orderService;

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void givenValidOrder_whenCreateOrder_ThenReturnsOrderCreated() throws Exception {
        // GIVEN
        OrderRequestDTO request = new OrderRequestDTO("Laptop", 2);
        Order expectedOrder = new Order(1L, request.product(), request.quantity());

        when(orderService.createOrder(request.product(), request.quantity())).thenReturn(expectedOrder);

        // WHEN
        ResultActions apiResult = mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)));

        // THEN
        apiResult.andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(expectedOrder.getId()))
                .andExpect(jsonPath("$.product").value(expectedOrder.getProduct()))
                .andExpect(jsonPath("$.quantity").value(expectedOrder.getQuantity()));
        verify(orderService).createOrder(request.product(), request.quantity());
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void givenInvalidOrder_whenCreateOrder_thenReturnsBadRequestWithMessage() throws Exception {
        // GIVEN
        OrderRequestDTO request = new OrderRequestDTO("Laptop", 0);

        when(orderService.createOrder(request.product(), request.quantity()))
                .thenThrow(new IllegalArgumentException("Quantity must be positive"));

        // WHEN
        ResultActions apiResult = mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)));

        // THEN
        apiResult.andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value("Quantity must be positive"));
    }

    // TODO: implement a test case for "getAllOrders"

    // TODO: implement two test cases for "cancelOrder"
    // - cancel existing order
    // - cancel non existing order
}