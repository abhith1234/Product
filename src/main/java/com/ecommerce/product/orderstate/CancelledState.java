package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;
import com.ecommerce.product.model.OrderItem;

public class CancelledState implements OrderItemState, OrderState {
    @Override
    public void confirmPayment(OrderItem orderItem) {
        throw new IllegalStateException("Cannot confirm cancelled order item.");
    }

    @Override
    public void cancelPayment(OrderItem orderItem) {
        throw new IllegalStateException("Order item is already cancelled.");
    }

    @Override
    public void ship(OrderItem orderItem) {
        throw new IllegalStateException("Cannot ship cancelled order item.");
    }

    @Override
    public void deliver(OrderItem orderItem) {
        throw new IllegalStateException("Cannot deliver cancelled order item.");
    }

    @Override
    public void failed(OrderItem orderItem) {
        throw new IllegalStateException("Cannot fail cancelled order item.");
    }

    @Override
    public String getStateName() {
        return "CANCELLED";
    }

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
}
