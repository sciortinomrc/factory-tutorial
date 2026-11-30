package com.meterian.checkout;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class CartTest {

    @Test
    void countsTheSumOfTheQuantitiesOfAllLines() {
        Cart cart = new Cart(List.of(
                new CartLine("book", new BigDecimal("10.00"), 2),
                new CartLine("pen", new BigDecimal("1.50"), 3)));

        assertEquals(5, cart.countItems());
    }

    @Test
    void countsMoreItemsThanTheLargestInteger() {
        Cart cart = new Cart(List.of(
                new CartLine("book", new BigDecimal("1.00"), Integer.MAX_VALUE),
                new CartLine("pen", new BigDecimal("1.00"), 1)));

        assertEquals(Integer.MAX_VALUE + 1L, cart.countItems());
    }
}
