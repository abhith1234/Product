package com.ecommerce.product.repo;

import com.ecommerce.product.model.Cart;
import com.ecommerce.product.model.Order;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {
    List<Order> findOrderByUserId(Long userId, PageRequest pageRequest);
}
