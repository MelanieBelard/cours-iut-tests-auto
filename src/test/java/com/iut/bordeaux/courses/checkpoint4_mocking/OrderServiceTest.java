package com.iut.bordeaux.courses.checkpoint4_mocking;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.iut.bordeaux.courses.checkpoint4_mocking.domain.Order;
import com.iut.bordeaux.courses.checkpoint4_mocking.domain.OrderService;
import com.iut.bordeaux.courses.checkpoint4_mocking.infra.OrderRepository;

public class OrderServiceTest {

    private OrderRepository repository;
    private OrderService service;

    @BeforeEach
    void setUp() {
        // TODO 1: create a mock of OrderRepository with mock(...)
        // Without stubbing, a mock returns null / false / 0 / an empty list.
        // repository = ...

        // TODO 2: build the service under test by hand, giving it the mock
        // service = new OrderService(repository);
    }

    // TODO: FIX the test using Mockito
    @Test
    void givenValidOrder_whenCreateOrder_ThenReturnsOrderCreated() {
        // GIVEN
        String product = "Laptop";
        int quantity = 2;
        Order expectedOrder = new Order(1L, product, quantity);

        // TODO 3: stub the repository so that save(...) returns expectedOrder
        // when(repository.save(any(Order.class))).thenReturn(expectedOrder);

        // WHEN
        // Order order = service.createOrder(product, quantity); // <- FIX ME

        // THEN
        // assertThat(order).isEqualTo(expectedOrder); // <- FIX ME
        // TODO 4: verify that save(...) was called exactly once
        // verify(repository).save(any(Order.class));
        assertThat(true).isTrue();
    }

    // TODO: implement tests for edge cases
    // - when quantity is invalid
    // - when product is invalid
    @Test
    void givenInvalidQuantity_whenCreateOrder_thenThrowsIllegalArgumentException() {
        // GIVEN

        // WHEN

        // THEN
        assertThat(true).isTrue();
    }

    @Test
    void givenInvalidProduct_whenCreateOrder_thenThrowsIllegalStateException() {
        // GIVEN
        // Hint: stub repository.existsByProduct(...) to return true

        // WHEN

        // THEN
        // Hint: verify(repository, never()).save(any(Order.class));
        assertThat(true).isTrue();
    }

    // TODO: implement tests for null/blank inputs using assertThrows
    // - when quantity is null
    // - when product is blank
    // - when product is null
    @Test
    void givenNullQuantity_whenCreateOrder_thenThrowsIllegalArgumentException() {
        // GIVEN

        // WHEN + THEN
        assertThat(true).isTrue();
    }

    @Test
    void givenBlankProduct_whenCreateOrder_thenThrowsIllegalArgumentException() {
        // GIVEN

        // WHEN + THEN
        assertThat(true).isTrue();
    }

    @Test
    void givenNullProduct_whenCreateOrder_thenThrowsIllegalArgumentException() {
        // GIVEN

        // WHEN + THEN
        assertThat(true).isTrue();
    }
}
