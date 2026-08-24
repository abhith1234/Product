package com.ecommerce.product.service;

import com.ecommerce.product.model.*;
import com.ecommerce.product.repo.CartRepo;
import com.ecommerce.product.repo.OrderItemRepo;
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
    private OrderItemRepo orderItemRepository;

    @Autowired
    private ProductRepo productRepository;

    @Override
    public List<Order> getOrdersByUser(Long userId,  Integer pageSize, Integer pageNumber) {
        return orderRepository.findOrderByUserId(userId, PageRequest.of(pageNumber,pageSize, Sort.by("createdAt").descending()));
    }

    @Override
    @Transactional
    public Order checkout(Long userId, String address) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalStateException("No active cart found for this user"));

        if (cart.getItems().isEmpty()) {
            throw new IllegalStateException("Cannot checkout an empty cart");
        }

        Order order = new Order();
        order.setItems(new ArrayList<>());
        order.setUserId(userId);
        order.setShippingAddress(address);
        order.setStatus(OrderStatus.PENDING);

        Double totalAmount = 0.0;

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
            orderItem.setStatus(OrderItemStatus.PENDING);
            orderItem.setOrderItemState(new com.ecommerce.product.orderstate.PendingState());

            Double currentPrice = product.getPrice();
            orderItem.setPriceAtPurchase(currentPrice);

            Double itemTotal = currentPrice * requiredQuantity;
            totalAmount = totalAmount + itemTotal;

            order.getItems().add(orderItem);
        }

        order.setTotalAmount(totalAmount);
        order.setStatus(OrderStatus.PENDING);

        Order savedOrder = orderRepository.save(order);

        List<Product> productsToUpdate = new ArrayList<>();
        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();
            product.setQuantity(product.getQuantity() - cartItem.getQuantity());
            productsToUpdate.add(product);
        }
        productRepository.saveAll(productsToUpdate);

        cartRepository.delete(cart);

        return savedOrder;
    }

    @Transactional
    public Order confirmPayment(Long orderId, String transactionId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("Order not found with id: " + orderId));
        if (order.getItems() == null || order.getItems().isEmpty()) {
            throw new IllegalStateException("Order has no items to update");
        }

        for (OrderItem item : order.getItems()) {
            item.getOrderItemState().confirmPayment(item);
        }

        order.setStatus(resolveOrderStatus(order));
        order.setTransactionId(transactionId);
        return orderRepository.save(order);
    }

    public Order failedOrder(Long orderId){
        Order order = orderRepository.findById(orderId)
                .orElseThrow(()-> new IllegalStateException("Order not found with id: " + orderId));
        if(order.getItems()==null || order.getItems().isEmpty()){
            throw new IllegalStateException("Order has no items to update");
        }

        for(OrderItem item: order.getItems()) {
            item.getOrderItemState().failed(item);
        }
        order.setStatus(resolveOrderStatus(order));
        return orderRepository.save(order);
    }

    @Transactional
    public Order cancelPayment(Long orderItemId) {
        OrderItem item = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new IllegalStateException("Order item not found with id: " + orderItemId));

        item.getOrderItemState().cancelPayment(item);

        Order order = item.getOrder();
        if (order == null) {
            throw new IllegalStateException("Order item is not associated with an order");
        }
        order.setStatus(resolveOrderStatus(order));
        return orderRepository.save(order);
    }

    @Transactional
    public Order shipOrder(Long orderItemId) {
        OrderItem item = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new IllegalStateException("Order item not found with id: " + orderItemId));

        item.getOrderItemState().ship(item);

        Order order = item.getOrder();
        if (order == null) {
            throw new IllegalStateException("Order item is not associated with an order");
        }
        order.setStatus(resolveOrderStatus(order));
        return orderRepository.save(order);
    }

    @Transactional
    public Order deliverOrder(Long orderItemId) {
        OrderItem item = orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new IllegalStateException("Order item not found with id: " + orderItemId));

        item.getOrderItemState().deliver(item);

        Order order = item.getOrder();
        if (order == null) {
            throw new IllegalStateException("Order item is not associated with an order");
        }
        order.setStatus(resolveOrderStatus(order));
        return orderRepository.save(order);
    }

    private OrderStatus resolveOrderStatus(Order order) {
        if (order.getItems() == null || order.getItems().isEmpty()) {
            return OrderStatus.PENDING;
        }

        boolean allPending = order.getItems().stream().allMatch(item -> item.getStatus() == OrderItemStatus.PENDING);
        boolean allConfirmed = order.getItems().stream().allMatch(item -> item.getStatus() == OrderItemStatus.CONFIRMED);
        boolean allShipped = order.getItems().stream().allMatch(item -> item.getStatus() == OrderItemStatus.SHIPPED);
        boolean allDelivered = order.getItems().stream().allMatch(item -> item.getStatus() == OrderItemStatus.DELIVERED);
        boolean allCancelled = order.getItems().stream().allMatch(item -> item.getStatus() == OrderItemStatus.CANCELLED);
        boolean allFailed = order.getItems().stream().allMatch(item -> item.getStatus()== OrderItemStatus.FAILED);
        if (allCancelled) {
            return OrderStatus.CANCELLED;
        }
        if (allDelivered) {
            return OrderStatus.DELIVERED;
        }
        if (allShipped) {
            return OrderStatus.SHIPPED;
        }
        if (allConfirmed) {
            return OrderStatus.CONFIRMED;
        }
        if(allFailed){
            return OrderStatus.FAILED;
        }
        return OrderStatus.PENDING;
    }

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalStateException("Order not found with id: " + orderId));
    }
}
