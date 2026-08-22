package com.ecommerce.product.dto;

import lombok.Data;

@Data
public class ProductDto {
    private Long id;
    private String title;
    private String imageUrl;
    private String description;
    private Double price;
    private CategoryDto category;
    private BrandDto brand;
    private Long quantity;
}
