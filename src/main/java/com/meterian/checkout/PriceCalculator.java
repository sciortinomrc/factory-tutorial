package com.meterian.checkout;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class PriceCalculator {

    private static final int DECIMALS = 2;
    private static final long ITEMS_FOR_MANY_ITEMS_DISCOUNT = 10;
    private static final BigDecimal MANY_ITEMS_DISCOUNT = new BigDecimal("1.00");

    public BigDecimal calculateTotal(Cart cart, Discount discount) {
        BigDecimal subtotal = cart.calculateSubtotal();
        BigDecimal discountAmount = discount.calculateAmount(subtotal).setScale(DECIMALS, RoundingMode.HALF_UP);
        BigDecimal totalAfterPercent = subtotal.subtract(discountAmount);
        return subtractManyItemsDiscount(cart, totalAfterPercent).setScale(DECIMALS);
    }

    private BigDecimal subtractManyItemsDiscount(Cart cart, BigDecimal total) {
        if (cart.countItems() < ITEMS_FOR_MANY_ITEMS_DISCOUNT) {
            return total;
        }
        return total.subtract(MANY_ITEMS_DISCOUNT).max(BigDecimal.ZERO);
    }
}
