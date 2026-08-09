package com.ecommerce.product.service;

import com.ecommerce.product.model.Order;

import java.util.List;

public interface IOrderService {
    List<Order> getOrdersByUser(Long userId,  Integer pageSize, Integer pageNumber);
    Order checkout(Long userId, String address);
}
