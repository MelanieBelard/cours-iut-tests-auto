package com.iut.bordeaux.courses.checkpoint4_mocking;

// Some imports (assertThrows, never, any) are unused for now: you will need them below.
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import com.iut.bordeaux.courses.checkpoint4_mocking.domain.Order;
import com.iut.bordeaux.courses.checkpoint4_mocking.domain.OrderService;
import com.iut.bordeaux.courses.checkpoint4_mocking.infra.OrderRepository;

public class OrderServiceTest {

    private OrderRepository repository;
    private OrderService service;

    @BeforeEach
    void setUp() {
        // Without stubbing, a mock returns null / false / 0 / an empty list.
        repository = mock(OrderRepository.class);
        service = new OrderService(repository);
    }

    // This is an example of a passing test using a mock
    @Test
    @Disabled("Next: remove this line when you reach this test")
    void givenValidOrder_whenCreateOrder_thenReturnsOrderCreated() {
        // GIVEN
        String product = "Laptop";
        int quantity = 2;
        Order expectedOrder = new Order(1L, product, quantity);
        Order toSave = new Order(null, product, quantity);
        when(repository.save(toSave)).thenReturn(expectedOrder);

        // WHEN
        Order order = service.createOrder(product, quantity);

        // THEN
        assertThat(order).isEqualTo(expectedOrder);
        verify(repository).save(toSave);
    }

    // Each test below fails on purpose: replace fail(...) with a real test
    // (OrderService is already implemented: you only write the tests).
    // Work top to bottom: every test is @Disabled, remove the annotation one by one.

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void givenInvalidQuantity_whenCreateOrder_thenThrowsIllegalArgumentException() {
        // Hint: quantity = 0, use assertThrows, then verify(repository, never()).save(any(Order.class))
        fail("TODO");
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void givenAlreadyOrderedProduct_whenCreateOrder_thenThrowsIllegalStateException() {
        // Hint: stub repository.existsByProduct(...) to return true, then verify save(...) is never called
        fail("TODO");
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void givenNullQuantity_whenCreateOrder_thenThrowsIllegalArgumentException() {
        // Hint: use assertThrows with a null Integer quantity
        fail("TODO");
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void givenBlankProduct_whenCreateOrder_thenThrowsIllegalArgumentException() {
        // Hint: use assertThrows with a blank product (" ")
        fail("TODO");
    }

    @Test
    @Disabled("Next: remove this line when you reach this test")
    void givenNullProduct_whenCreateOrder_thenThrowsIllegalArgumentException() {
        // Hint: use assertThrows with a null product
        fail("TODO");
    }
}
