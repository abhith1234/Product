package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;

public class DeliveredState implements OrderState {
    @Override
    public void confirmPayment(Order order) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public void cancelPayment(Order order) {
        throw new IllegalStateException("Cannot cancel delivered order.");
    }

    @Override
    public void ship(Order order) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Order is already delivered.");
    }

    @Override
    public String getStateName() {
        return "DELIVERED";
    }
}
