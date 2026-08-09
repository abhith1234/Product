package com.ecommerce.product.dto;

import lombok.Data;

@Data
public class CheckoutOrderDto {
    private Long userId;
    private String address;
}
