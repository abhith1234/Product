package com.ecommerce.product.service;

import com.ecommerce.product.model.Brand;

import java.util.List;

public interface IBrandService {
    Brand createBrand(Brand brand);
    List<Brand> getBrands();
    void deleteBrand(Long id);
}
