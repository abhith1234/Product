package com.ecommerce.product.model;

import com.ecommerce.product.orderstate.*;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PostLoad;
import jakarta.persistence.Transient;
import lombok.Data;

@Data
@Entity
public class OrderItem extends Base{
    @ManyToOne
    @JsonBackReference
    private Order order;
    @ManyToOne
    private Product product;
    private Integer quantity;
    private Double priceAtPurchase;
    private OrderItemStatus status;

    @Transient
    private OrderItemState orderItemState;

    public OrderItem() {
        this.status = OrderItemStatus.PENDING;
        this.orderItemState = new PendingState();
    }

    @PostLoad
    private void initOrderItemState() {
        if (this.status == null) {
            this.status = OrderItemStatus.PENDING;
        }
        switch (this.status) {
            case PENDING -> this.orderItemState = new PendingState();
            case CONFIRMED -> this.orderItemState = new ConfirmedState();
            case SHIPPED -> this.orderItemState = new ShippedState();
            case DELIVERED -> this.orderItemState = new DeliveredState();
            case CANCELLED -> this.orderItemState = new CancelledState();
            case FAILED -> this.orderItemState = new FailedState();
            default -> this.orderItemState = new PendingState();
        }
    }
}
