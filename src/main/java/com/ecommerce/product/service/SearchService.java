package com.ecommerce.product.service;

import com.ecommerce.product.model.Brand;
import com.ecommerce.product.model.Category;
import com.ecommerce.product.model.Product;
import com.ecommerce.product.repo.ProductRepo;
import jakarta.persistence.criteria.Join;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class SearchService implements ISearchService{

    @Autowired
    private ProductRepo productRepo;

    @Override
    public Page<Product> searchProducts(String query, Integer pageSize, Integer pageNumber, String category, String brand) {
        // 1. Setup sorting
        Sort finalSort = Sort.by("price").descending().and(Sort.by("id").descending());

        // 2. Initialize Specification
        Specification<Product> spec = (root, q, cb) -> cb.conjunction();

        // 3. Handle @ManyToOne Category Filter with a Join
        if (category != null && !category.trim().isEmpty()) {
            spec = spec.and((root, q, cb) -> {
                Join<Product, Category> categoryJoin = root.join("category");
                // Adjust "name" to your Category entity's field name if different
                return cb.equal(categoryJoin.get("title"), category);
            });
        }

        // 4. Handle @ManyToOne Brand Filter with a Join
        if (brand != null && !brand.trim().isEmpty()) {
            spec = spec.and((root, q, cb) -> {
                Join<Product, Brand> brandJoin = root.join("brand");
                // Adjust "name" to your Brand entity's field name if different
                return cb.equal(brandJoin.get("title"), brand);
            });
        }

        // 5. Add Title search filter (skips if query is null or "")
        if (query != null && !query.trim().isEmpty()) {
            spec = spec.and((root, q, cb) ->
                    cb.like(cb.lower(root.get("title")), "%" + query.toLowerCase() + "%")
            );
        }

        // 6. Execute query
        return productRepo.findAll(spec, PageRequest.of(pageNumber, pageSize, finalSort));
    }
}
