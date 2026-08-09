package com.ecommerce.product.orderstate;

import com.ecommerce.product.model.Order;

public interface OrderState {
    void confirmPayment(Order order);
    void cancelPayment(Order order);
    void ship(Order order);
    void deliver(Order order);
    String getStateName();
}
