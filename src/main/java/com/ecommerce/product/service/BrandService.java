package com.ecommerce.product.service;

import com.ecommerce.product.model.Brand;
import com.ecommerce.product.repo.BrandRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandService implements IBrandService {

    @Autowired
    private BrandRepo brandRepo;

    @Override
    public Brand createBrand(Brand brand) {
        if (brand.getId() == null) {
            return brandRepo.save(brand);
        }
            Brand existingBrand = brandRepo.findById(brand.getId()).orElse(null);
            if (existingBrand != null) {
                existingBrand.setTitle(brand.getTitle());
                existingBrand.setDescription(brand.getDescription());
                return brandRepo.save(existingBrand);
            }
            else throw new IllegalStateException("Brand with id " + brand.getId() + " does not exist.");

    }

    @Override
    public List<Brand> getBrands() {
        return brandRepo.findAll();
    }

    @Override
    public void deleteBrand(Long id) {
        brandRepo.deleteById(id);
    }
}
