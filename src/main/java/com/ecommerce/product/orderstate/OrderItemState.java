package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.OrderItem;

public interface OrderItemState {
    void confirmPayment(OrderItem orderItem);
    void cancelPayment(OrderItem orderItem);
    void ship(OrderItem orderItem);
    void deliver(OrderItem orderItem);
    void failed(OrderItem orderItem);
    String getStateName();
}
