package com.ecommerce.product.service;

import com.ecommerce.product.model.Product;

import java.util.List;

public interface IProductService {
    Product getProductById(Long id);

    List<Product> getAllProducts();

    Product createProduct(Product product);

    Product replaceProduct(Product input,Long id);

    void deleteProduct(Long id);

    Product getProductDetailsBasedOnUserRole(Long productId,Long userId);
}
