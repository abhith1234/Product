package com.ecommerce.product.controller;

import com.ecommerce.product.dto.BrandDto;
import com.ecommerce.product.dto.CategoryDto;
import com.ecommerce.product.model.Brand;
import com.ecommerce.product.model.Category;
import com.ecommerce.product.service.IBrandService;
import com.ecommerce.product.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
//@CrossOrigin(origins = "http://localhost:4200")
public class MasterController {

    @Autowired
    private ICategoryService categoryService;

    @Autowired
    private IBrandService brandService;

    @PostMapping("/category")
    public CategoryDto createCategory(@RequestBody CategoryDto dto) {
        return from(categoryService.createCategory(from(dto)));
    }

    @PostMapping("/brand")
    public BrandDto createBrand(@RequestBody BrandDto dto) {
        return from(brandService.createBrand(from(dto)));
    }

    @PutMapping("/category")
    public CategoryDto updateCategory(@RequestBody CategoryDto dto) {
        return from(categoryService.createCategory(from(dto)));
    }

    @PutMapping("/brand")
    public BrandDto updateBrand(@RequestBody BrandDto dto) {
        return from(brandService.createBrand(from(dto)));
    }

    @GetMapping("/category")
    public List<CategoryDto> listCategories() {
        return categoryService.getCategories().stream().map(this::from).collect(Collectors.toList());
    }

    @GetMapping("/brand")
    public List<BrandDto> listBrands() {
        return brandService.getBrands().stream().map(this::from).collect(Collectors.toList());
    }

    @DeleteMapping("/category/{id}")
    public void deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
    }

    @DeleteMapping("/brand/{id}")
    public void deleteBrand(@PathVariable Long id) {
        brandService.deleteBrand(id);
    }

    private BrandDto from(Brand brand){
        BrandDto res = new BrandDto();
        res.setId(brand.getId());
        res.setTitle(brand.getTitle());
        res.setDescription(brand.getDescription());
        return res;
    }

    private Brand from(BrandDto dto){
        Brand brand = new Brand();
        brand.setId(dto.getId());
        brand.setTitle(dto.getTitle());
        brand.setDescription(dto.getDescription());
        return brand;
    }

    private Category from(CategoryDto categoryDto){
        Category category = new Category();
        category.setId(categoryDto.getId());
        category.setTitle(categoryDto.getTitle());
        category.setDescription(categoryDto.getDescription());
        return category;
    }

    private CategoryDto from(Category category){
        CategoryDto res = new CategoryDto();
        res.setId(category.getId());
        res.setTitle(category.getTitle());
        res.setDescription(category.getDescription());
        return res;
    }
}
