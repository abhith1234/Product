package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;
import com.ecommerce.product.model.OrderItem;
import com.ecommerce.product.model.OrderItemStatus;
import com.ecommerce.product.model.OrderStatus;

public class PendingState implements OrderItemState, OrderState {
    @Override
    public void confirmPayment(OrderItem orderItem) {
        orderItem.setStatus(OrderItemStatus.CONFIRMED);
        orderItem.setOrderItemState(new ConfirmedState());
    }

    @Override
    public void cancelPayment(OrderItem orderItem) {
        orderItem.setStatus(OrderItemStatus.CANCELLED);
        orderItem.setOrderItemState(new CancelledState());
    }

    @Override
    public void ship(OrderItem orderItem) {
        throw new IllegalStateException("Cannot ship order in PENDING state. Payment must be confirmed first.");
    }

    @Override
    public void deliver(OrderItem orderItem) {
        throw new IllegalStateException("Cannot deliver order in PENDING state.");
    }

    @Override
    public void failed(OrderItem orderItem) {
        orderItem.setStatus(OrderItemStatus.CANCELLED);
        orderItem.setOrderItemState(new CancelledState());
    }

    @Override
    public String getStateName() {
        return "PENDING";
    }

    @Override
    public void confirmPayment(Order order) {
        order.setStatus(OrderStatus.CONFIRMED);
    }

    @Override
    public void cancelPayment(Order order) {
        order.setStatus(OrderStatus.CANCELLED);
    }

    @Override
    public void ship(Order order) {
        throw new IllegalStateException("Cannot ship order in PENDING state. Payment must be confirmed first.");
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Cannot deliver order in PENDING state.");
    }
}
