package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;

public class CancelledState implements OrderState {
    @Override
    public void confirmPayment(Order order) {
        throw new IllegalStateException("Cannot confirm cancelled order.");
    }

    @Override
    public void cancelPayment(Order order) {
        throw new IllegalStateException("Order is already cancelled.");
    }

    @Override
    public void ship(Order order) {
        throw new IllegalStateException("Cannot ship cancelled order.");
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Cannot deliver cancelled order.");
    }

    @Override
    public String getStateName() {
        return "CANCELLED";
    }
}
