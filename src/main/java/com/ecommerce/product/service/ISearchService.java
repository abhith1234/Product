package com.ecommerce.product.service;

import com.ecommerce.product.model.Product;
import org.springframework.data.domain.Page;

public interface ISearchService {
    Page<Product> searchProducts(String query, Integer pageSize, Integer pageNumber, String category, String brand);
}
