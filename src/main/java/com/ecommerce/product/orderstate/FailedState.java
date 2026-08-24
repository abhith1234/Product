package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;
import com.ecommerce.product.model.OrderItem;

public class FailedState implements OrderItemState, OrderState {
    @Override
    public void confirmPayment(OrderItem orderItem) {
        throw new IllegalStateException("Cannot confirm payment for failed order item.");
    }

    @Override
    public void cancelPayment(OrderItem orderItem) {
        throw new IllegalStateException("Cannot cancel failed order item.");
    }

    @Override
    public void ship(OrderItem orderItem) {
        throw new IllegalStateException("Cannot ship failed order item.");
    }

    @Override
    public void deliver(OrderItem orderItem) {
        throw new IllegalStateException("Cannot deliver failed order item.");
    }

    @Override
    public void failed(OrderItem orderItem) {
        throw new IllegalStateException("Cannot fail already failed state");
    }

    @Override
    public String getStateName() {
        return "FAILED";
    }

    @Override
    public void confirmPayment(Order order) {
        throw new IllegalStateException("Cannot confirm payment for failed order.");
    }

    @Override
    public void cancelPayment(Order order) {
        throw new IllegalStateException("Cannot cancel failed order.");
    }

    @Override
    public void ship(Order order) {
        throw new IllegalStateException("Cannot ship failed order.");
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Cannot deliver failed order.");
    }
}
