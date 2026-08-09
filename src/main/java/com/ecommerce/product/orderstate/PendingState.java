package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;
import com.ecommerce.product.model.OrderStatus;

public class PendingState implements OrderState {
    @Override
    public void confirmPayment(Order order) {
        order.setStatus(OrderStatus.CONFIRMED);
        order.setOrderState(new ConfirmedState());
    }

    @Override
    public void cancelPayment(Order order) {
        order.setStatus(OrderStatus.CANCELLED);
        order.setOrderState(new CancelledState());
    }

    @Override
    public void ship(Order order) {
        throw new IllegalStateException("Cannot ship order in PENDING state. Payment must be confirmed first.");
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Cannot deliver order in PENDING state.");
    }

    @Override
    public String getStateName() {
        return "PENDING";
    }
}
