package com.meterian.checkout;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class PriceCalculatorTest {

    private final PriceCalculator priceCalculator = new PriceCalculator();

    @Test
    void addsThePricesOfAllLines() {
        Cart cart = new Cart(List.of(
                new CartLine("book", new BigDecimal("10.00"), 2),
                new CartLine("pen", new BigDecimal("1.50"), 1)));

        assertEquals(new BigDecimal("21.50"), priceCalculator.calculateTotal(cart, Discount.NONE));
    }

    @Test
    void subtractsTheDiscount() {
        Cart cart = new Cart(List.of(new CartLine("book", new BigDecimal("20.00"), 1)));

        assertEquals(new BigDecimal("18.00"), priceCalculator.calculateTotal(cart, new Discount(10)));
    }

    @Test
    void roundsHalfACentOfTheDiscountUp() {
        Cart cart = new Cart(List.of(new CartLine("book", new BigDecimal("19.95"), 1)));

        assertEquals(new BigDecimal("17.95"), priceCalculator.calculateTotal(cart, new Discount(10)));
    }

    @Test
    void subtractsOneForTenItems() {
        Cart cart = new Cart(List.of(new CartLine("pen", new BigDecimal("2.00"), 10)));

        assertEquals(new BigDecimal("19.00"), priceCalculator.calculateTotal(cart, Discount.NONE));
    }

    @Test
    void doesNotSubtractOneForNineItems() {
        Cart cart = new Cart(List.of(new CartLine("pen", new BigDecimal("2.00"), 9)));

        assertEquals(new BigDecimal("18.00"), priceCalculator.calculateTotal(cart, Discount.NONE));
    }

    @Test
    void countsTheQuantityOfEachLineForTheDiscountForManyItems() {
        Cart cart = new Cart(List.of(
                new CartLine("pen", new BigDecimal("2.00"), 6),
                new CartLine("book", new BigDecimal("10.00"), 4)));

        assertEquals(new BigDecimal("51.00"), priceCalculator.calculateTotal(cart, Discount.NONE));
    }

    @Test
    void subtractsOneForManyItemsAfterTheDiscountInPercent() {
        Cart cart = new Cart(List.of(new CartLine("pen", new BigDecimal("2.00"), 10)));

        assertEquals(new BigDecimal("17.00"), priceCalculator.calculateTotal(cart, new Discount(10)));
    }

    @Test
    void doesNotMakeTheTotalLessThanZeroForManyItems() {
        Cart cart = new Cart(List.of(new CartLine("sticker", new BigDecimal("0.05"), 10)));

        assertEquals(new BigDecimal("0.00"), priceCalculator.calculateTotal(cart, Discount.NONE));
    }
}
