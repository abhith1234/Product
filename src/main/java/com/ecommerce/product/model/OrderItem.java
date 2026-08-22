package com.ecommerce.product.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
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
    private
}
