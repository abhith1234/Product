package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;
import com.ecommerce.product.model.OrderItem;
import com.ecommerce.product.model.OrderItemStatus;

public class DeliveredState implements OrderItemState, OrderState {
    @Override
    public void confirmPayment(OrderItem orderItem) {
        throw new IllegalStateException("Order item is already delivered.");
    }

    @Override
    public void cancelPayment(OrderItem orderItem) {
        throw new IllegalStateException("Cannot cancel delivered order item.");
    }

    @Override
    public void ship(OrderItem orderItem) {
        throw new IllegalStateException("Order item is already delivered.");
    }

    @Override
    public void deliver(OrderItem orderItem) {
        throw new IllegalStateException("Order item is already delivered.");
    }

    @Override
    public void failed(OrderItem orderItem) {
        throw new IllegalStateException("Cannot fail delivered order item state.");
    }

    @Override
    public String getStateName() {
        return "DELIVERED";
    }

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
}
