package com.ecommerce.product.model;

import com.ecommerce.product.orderstate.OrderState;
import com.ecommerce.product.orderstate.PendingState;
import com.ecommerce.product.orderstate.ConfirmedState;
import com.ecommerce.product.orderstate.ShippedState;
import com.ecommerce.product.orderstate.DeliveredState;
import com.ecommerce.product.orderstate.CancelledState;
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

    @Transient
    private OrderState orderState;

    public Order() {
        this.orderState = new PendingState();
    }

    @PostLoad
    private void initOrderState() {
        if (this.status == null) {
            this.status = OrderStatus.PENDING;
        }
        switch (this.status) {
            case PENDING:
                this.orderState = new PendingState();
                break;
            case CONFIRMED:
                this.orderState = new ConfirmedState();
                break;
            case SHIPPED:
                this.orderState = new ShippedState();
                break;
            case DELIVERED:
                this.orderState = new DeliveredState();
                break;
            case CANCELLED:
                this.orderState = new CancelledState();
                break;
            default:
                this.orderState = new PendingState();
        }
    }
}
