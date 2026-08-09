package com.ecommerce.product.service;

import com.ecommerce.product.dto.UserDto;
import com.ecommerce.product.exception.ProductAlreadyExistsException;
import com.ecommerce.product.exception.ProductNotFoundException;
import com.ecommerce.product.model.Product;
import com.ecommerce.product.model.State;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import com.ecommerce.product.repo.ProductRepo;
import org.springframework.web.client.RestTemplate;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService implements IProductService{

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    RedisTemplate<String, Object> redisTemplate;

    @Override
    public Product getProductById(Long id) {
        Optional<Product> productOptional = productRepo.findById(id);
        return productOptional.orElse(null);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    @Override
    public Product createProduct(Product product) {
        if(product.getId()==null){
            return productRepo.save(product);
        }
        Optional<Product> productOptional = productRepo.findById(product.getId());
        if(productOptional.isEmpty()) {
            return productRepo.save(product);
        } else {
            throw new ProductAlreadyExistsException("Please try out some other product id");
        }
    }

    @Override
    public Product replaceProduct(Product input, Long id) {
        input.setId(id);
        Optional<Product> product = productRepo.findById(id);
        if(product.isPresent()) {
            input.setLastUpdatedAt(new Date());
            return productRepo.save(input);
        } else {
            throw new ProductNotFoundException("product not found with this id");
        }
    }

    @Override
    public void deleteProduct(Long id) {
        Optional<Product> product = productRepo.findById(id);
        if (product.isEmpty()) {
            throw new ProductNotFoundException("product not found with this id");
        } else {
            Product p = product.get();
            if(p.getState().equals(State.ACTIVE)) {
                p.setState(State.INACTIVE);
                productRepo.save(p);
            } else {
                productRepo.deleteById(id);
            }
        }
    }

    @Override
    public Product getProductDetailsBasedOnUserRole(Long productId, Long userId) {
        Optional<Product> optionalProduct = productRepo.findById(productId);
        if(optionalProduct.isPresent()) {
            //check if product is private or public

            UserDto userDtoFromRedis = (UserDto) redisTemplate.opsForValue().get(String.valueOf(userId));
            if(userDtoFromRedis !=null) {
                System.out.println(userDtoFromRedis.getEmailId());
                return optionalProduct.get();
            }
            UserDto userDto= restTemplate.getForEntity("http://userservice/users/{userId}", UserDto.class, userId).getBody();
            if(userDto !=null) {
                redisTemplate.opsForValue().set(String.valueOf(userId), userDto);
                System.out.println(userDto.getEmailId());
                return optionalProduct.get();
            }
        }

        return null;
    }
}
