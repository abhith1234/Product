package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;
import com.ecommerce.product.model.OrderStatus;

public class ConfirmedState implements OrderState {
    @Override
    public void confirmPayment(Order order) {
        throw new IllegalStateException("Order is already confirmed.");
    }

    @Override
    public void cancelPayment(Order order) {
        throw new IllegalStateException("Cannot cancel order after payment confirmation.");
    }

    @Override
    public void ship(Order order) {
        order.setStatus(OrderStatus.SHIPPED);
        order.setOrderState(new ShippedState());
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Cannot deliver order in CONFIRMED state. Order must be shipped first.");
    }

    @Override
    public String getStateName() {
        return "CONFIRMED";
    }
}
