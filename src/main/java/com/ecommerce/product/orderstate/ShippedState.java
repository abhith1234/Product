package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;
import com.ecommerce.product.model.OrderStatus;

public class ShippedState implements OrderState {
    @Override
    public void confirmPayment(Order order) {
        throw new IllegalStateException("Order is already confirmed.");
    }

    @Override
    public void cancelPayment(Order order) {
        throw new IllegalStateException("Cannot cancel order after shipment.");
    }

    @Override
    public void ship(Order order) {
        throw new IllegalStateException("Order is already shipped.");
    }

    @Override
    public void deliver(Order order) {
        order.setStatus(OrderStatus.DELIVERED);
        order.setOrderState(new DeliveredState());
    }

    @Override
    public String getStateName() {
        return "SHIPPED";
    }
}
