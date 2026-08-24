package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;
import com.ecommerce.product.model.OrderItem;
import com.ecommerce.product.model.OrderItemStatus;
import com.ecommerce.product.model.OrderStatus;

public class ConfirmedState implements OrderItemState, OrderState {
    @Override
    public void confirmPayment(OrderItem orderItem) {
        throw new IllegalStateException("Order item is already confirmed.");
    }

    @Override
    public void cancelPayment(OrderItem orderItem) {
        orderItem.setStatus(OrderItemStatus.CONFIRMED);
        orderItem.setOrderItemState(new ConfirmedState());
    }

    @Override
    public void ship(OrderItem orderItem) {
        orderItem.setStatus(OrderItemStatus.SHIPPED);
        orderItem.setOrderItemState(new ShippedState());
    }

    @Override
    public void deliver(OrderItem orderItem) {
        throw new IllegalStateException("Cannot deliver order item in CONFIRMED state. Order item must be shipped first.");
    }

    @Override
    public void failed(OrderItem orderItem) {
        throw new IllegalStateException("Cannot fail order item in CONFIRMED state.");
    }

    @Override
    public String getStateName() {
        return "CONFIRMED";
    }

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
    }

    @Override
    public void deliver(Order order) {
        throw new IllegalStateException("Cannot deliver order in CONFIRMED state. Order must be shipped first.");
    }
}
