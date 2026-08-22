package com.ecommerce.product.service;

import com.ecommerce.product.model.*;
import com.ecommerce.product.repo.CartRepo;
import com.ecommerce.product.repo.OrderRepo;
import com.ecommerce.product.repo.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService implements IOrderService{
    @Autowired
    private CartRepo cartRepository;

    @Autowired
    private OrderRepo orderRepository;

    @Autowired
    private ProductRepo productRepository;

    @Override
    public List<Order> getOrdersByUser(Long userId,  Integer pageSize, Integer pageNumber) {
        return orderRepository.findOrderByUserId(userId, PageRequest.of(pageNumber,pageSize, Sort.by("createdAt").descending()));
    }

    @Override
    @Transactional
    public Order checkout(Long userId, String address) {
        // 1. Fetch the active cart
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalStateException("No active cart found for this user"));

        if (cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cannot checkout an empty cart");
        }

        // 2. Create and populate the Order entity
        Order order = new Order();
        order.setItems(new ArrayList<>());
        order.setUserId(userId);
        order.setShippingAddress(address);
        order.setStatus(OrderStatus.PENDING);

        Double totalAmount = 0.0;

        // 3. Validate quantity and calculate totalAmount in single pass
        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();
            Integer requiredQuantity = cartItem.getQuantity();
            
            if (product.getQuantity() < requiredQuantity) {
                throw new IllegalStateException("Insufficient quantity for product: " + product.getTitle() + 
                    ". Available: " + product.getQuantity() + ", Required: " + requiredQuantity);
            }

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(requiredQuantity);

            Double currentPrice = product.getPrice();
            orderItem.setPriceAtPurchase(currentPrice);

            Double itemTotal = currentPrice * requiredQuantity;
            totalAmount = totalAmount + itemTotal;

            order.getItems().add(orderItem);
        }

        order.setTotalAmount(totalAmount);

        // 4. Save the order (CascadeType.ALL will automatically save order items)
        Order savedOrder = orderRepository.save(order);

        // 5. Update product quantities in batch after successful order creation
        List<Product> productsToUpdate = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();
            product.setQuantity(product.getQuantity() - cartItem.getQuantity());
            productsToUpdate.add(product);
        }
        productRepository.saveAll(productsToUpdate);

        // 6. Delete the cart from MySQL
        cartRepository.delete(cart);

        return savedOrder;
    }

    @Transactional
    public Order confirmPayment(Long orderId, String transactionId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("Order not found with id: " + orderId));
        order.getOrderState().confirmPayment(order);
        order.setTransactionId(transactionId);
        return orderRepository.save(order);
    }

    @Transactional
    public Order cancelPayment(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("Order not found with id: " + orderId));
        order.getOrderState().cancelPayment(order);
        return orderRepository.save(order);
    }

    @Transactional
    public Order shipOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("Order not found with id: " + orderId));
        order.getOrderState().ship(order);
        return orderRepository.save(order);
    }

    @Transactional
    public Order deliverOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("Order not found with id: " + orderId));
        order.getOrderState().deliver(order);
        return orderRepository.save(order);
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("Order not found with id: " + orderId));
    }
}
