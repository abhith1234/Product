package com.ecommerce.product.dto;

import com.ecommerce.product.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderStatusResponseDto {
    private Long orderId;
    private OrderStatus currentStatus;
    private String message;
}
