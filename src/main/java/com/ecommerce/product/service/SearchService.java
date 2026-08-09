package com.ecommerce.product.service;

import com.ecommerce.product.model.Product;
import com.ecommerce.product.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class SearchService implements ISearchService{

    @Autowired
    private ProductRepo productRepo;
    @Override
    public Page<Product> searchProducts(String query, Integer pageSize, Integer pageNumber) {
        Sort sortByPrice_Desc  = Sort.by("price").descending();
        Sort sortById_Desc = Sort.by("id").descending();
        Sort finalSort = sortByPrice_Desc.and(sortById_Desc);

        return productRepo.findProductByTitle(query, PageRequest.of(pageNumber,pageSize, finalSort));
    }
}
