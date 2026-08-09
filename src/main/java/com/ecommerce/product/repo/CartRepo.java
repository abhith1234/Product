package com.ecommerce.product.repo;

import com.ecommerce.product.model.Cart;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepo extends JpaRepository<Cart, Long> {
    @EntityGraph(attributePaths = {"items"})
    Optional<Cart> findByUserId(Long userId);
}
