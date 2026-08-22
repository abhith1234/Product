package com.ecommerce.product.controller;

import com.ecommerce.product.commons.ApplicationCommons;
import com.ecommerce.product.dto.BrandDto;
import com.ecommerce.product.dto.CategoryDto;
import com.ecommerce.product.dto.ProductDto;
import com.ecommerce.product.model.Brand;
import com.ecommerce.product.model.Category;
import com.ecommerce.product.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.ecommerce.product.service.ProductService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    ApplicationCommons applicationCommons;

    @GetMapping
    public List<ProductDto> getAllProducts(){
        List<Product> products = productService.getAllProducts();
        List<ProductDto> response = new ArrayList<>();
        for(Product product : products) {
            ProductDto productDto = from(product);
            response.add(productDto);
        }
        return response;
    }

    @GetMapping("{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable("id") Long productId, @RequestHeader("Authorization") String token){
        if(productId <= 0) {
            throw new IllegalArgumentException("INVALID INPUT");
        }

        //applicationCommons.validateToken(token);

        Product product = productService.getProductById(productId);
        if (product != null) {
            ProductDto productDto = from(product);
            return new ResponseEntity<>(productDto, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ProductDto createProduct(@RequestBody ProductDto product){
        Product inputProduct = from(product);
        Product output = productService.createProduct(inputProduct);
        return from(output);
    }

    @PutMapping("{id}")
    public ProductDto replaceProduct(@PathVariable Long id,
                                     @RequestBody ProductDto input)  {
        Product inputProduct = from(input);
        Product product = productService.replaceProduct(inputProduct,id);
        return from(product);
    }

    @DeleteMapping("{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    @GetMapping("/{productId}/{userId}")
    public ProductDto getProductDetailsBasedOnUserRole(@PathVariable Long productId, @PathVariable Long userId) {
        Product product = productService.getProductDetailsBasedOnUserRole(productId,userId);
        return from(product);
    }

    private ProductDto from(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setTitle(product.getTitle());
        productDto.setId(product.getId());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        productDto.setImageUrl(product.getImageUrl());
        productDto.setQuantity(product.getQuantity());
        if(product.getCategory() != null) {
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setDescription(product.getCategory().getDescription());
            categoryDto.setTitle(product.getCategory().getTitle());
            categoryDto.setId(product.getCategory().getId());
            productDto.setCategory(categoryDto);
        }
        if(product.getBrand() != null) {
            BrandDto brandDto = new BrandDto();
            brandDto.setDescription(product.getBrand().getDescription());
            brandDto.setTitle(product.getBrand().getTitle());
            brandDto.setId(product.getBrand().getId());
            productDto.setBrand(brandDto);
        }
        return productDto;
    }

    private Product from(ProductDto productDto) {
        Product product = new Product();
        product.setId(productDto.getId());
        product.setTitle(productDto.getTitle());
        product.setPrice(productDto.getPrice());
        product.setImageUrl(productDto.getImageUrl());
        product.setDescription(productDto.getDescription());
        product.setQuantity(productDto.getQuantity());
        if(productDto.getCategory() != null) {
            Category category = new Category();
            category.setTitle(productDto.getCategory().getTitle());
            category.setId(productDto.getCategory().getId());
            product.setCategory(category);
        }
        if(productDto.getBrand() != null) {
            Brand brand = new Brand();
            brand.setTitle(productDto.getBrand().getTitle());
            brand.setId(productDto.getBrand().getId());
            product.setBrand(brand);
        }
        return product;
    }
}
