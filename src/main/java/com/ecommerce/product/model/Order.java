package com.ecommerce.product.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "orders")
public class Order extends Base{
    private Long userId;
    private Double totalAmount;
    private OrderStatus status;
    private String shippingAddress;
    private String TransactionId;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items;

    @PrePersist
    @PreUpdate
    private void syncStatusFromItems() {
        if (items == null || items.isEmpty()) {
            if (this.status == null) {
                this.status = OrderStatus.PENDING;
            }
            return;
        }

        boolean allPending = items.stream().allMatch(item -> item.getStatus() == OrderItemStatus.PENDING);
        boolean allConfirmed = items.stream().allMatch(item -> item.getStatus() == OrderItemStatus.CONFIRMED);
        boolean allShipped = items.stream().allMatch(item -> item.getStatus() == OrderItemStatus.SHIPPED);
        boolean allDelivered = items.stream().allMatch(item -> item.getStatus() == OrderItemStatus.DELIVERED);
        boolean allCancelled = items.stream().allMatch(item -> item.getStatus() == OrderItemStatus.CANCELLED);

        if (allCancelled) {
            this.status = OrderStatus.CANCELLED;
        } else if (allDelivered) {
            this.status = OrderStatus.DELIVERED;
        } else if (allShipped) {
            this.status = OrderStatus.SHIPPED;
        } else if (allConfirmed) {
            this.status = OrderStatus.CONFIRMED;
        } else {
            this.status = OrderStatus.PENDING;
        }
    }
}
