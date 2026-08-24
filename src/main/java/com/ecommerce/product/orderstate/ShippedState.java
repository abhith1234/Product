package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;
import com.ecommerce.product.model.OrderItem;
import com.ecommerce.product.model.OrderItemStatus;
import com.ecommerce.product.model.OrderStatus;

public class ShippedState implements OrderItemState, OrderState {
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
        throw new IllegalStateException("Order item is already shipped.");
    }

    @Override
    public void deliver(OrderItem orderItem) {
        orderItem.setStatus(OrderItemStatus.DELIVERED);
        orderItem.setOrderItemState(new DeliveredState());
    }

    @Override
    public void failed(OrderItem orderItem) {
        throw new IllegalStateException("Cannot fail shipped order.");
    }

    @Override
    public String getStateName() {
        return "SHIPPED";
    }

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
    }
}
