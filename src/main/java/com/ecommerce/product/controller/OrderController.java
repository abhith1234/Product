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

    @PostMapping("/items/{orderItemId}/cancel-payment")
    public ResponseEntity<Order> cancelPayment(@PathVariable Long orderItemId) {
        Order order = orderService.cancelPayment(orderItemId);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/{orderId}/failed")
    public ResponseEntity<Order> orderFailed(@PathVariable Long orderId){
        Order order = orderService.failedOrder(orderId);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/items/{orderItemId}/ship")
    public ResponseEntity<Order> shipOrder(@PathVariable Long orderItemId) {
        Order order = orderService.shipOrder(orderItemId);
        return ResponseEntity.ok(order);
    }

    @PostMapping("/items/{orderItemId}/deliver")
    public ResponseEntity<Order> deliverOrder(@PathVariable Long orderItemId) {
        Order order = orderService.deliverOrder(orderItemId);
        return ResponseEntity.ok(order);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long orderId) {
        Order order = orderService.getOrderById(orderId);
        return ResponseEntity.ok(order);
    }
}
