package com.ecommerce.product.controller;

import com.ecommerce.product.dto.CheckoutOrderDto;
import com.ecommerce.product.model.Order;
import com.ecommerce.product.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Order>> getOrdersByUser(
            @PathVariable Long userId,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(defaultValue = "0") Integer pageNumber) {
        List<Order> orders = orderService.getOrdersByUser(userId, pageSize, pageNumber);
        return ResponseEntity.ok(orders);
    }

    @PostMapping("/checkout")
    public ResponseEntity<Order> checkout(
            @RequestBody CheckoutOrderDto checkoutOrderDto) {
        Order order = orderService.checkout(checkoutOrderDto.getUserId(), checkoutOrderDto.getAddress());
        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @GetMapping("/{orderId}/confirm-payment")
    public ResponseEntity<Order> confirmPayment(@PathVariable Long orderId, @RequestParam("transaction_id") String transactionId) {
        Order order = orderService.confirmPayment(orderId, transactionId);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/{orderId}/cancel-payment")
    public ResponseEntity<Order> cancelPayment(@PathVariable Long orderId) {
        Order order = orderService.cancelPayment(orderId);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/{orderId}/ship")
    public ResponseEntity<Order> shipOrder(@PathVariable Long orderId) {
        Order order = orderService.shipOrder(orderId);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/{orderId}/deliver")
    public ResponseEntity<Order> deliverOrder(@PathVariable Long orderId) {
        Order order = orderService.deliverOrder(orderId);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long orderId) {
        Order order = orderService.getOrderById(orderId);
        return ResponseEntity.ok(order);
    }
}
