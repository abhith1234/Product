package com.ecommerce.product.controller;

import com.ecommerce.product.dto.AddToCartRequestDto;
import com.ecommerce.product.dto.UpdateCartItemRequestDto;
import com.ecommerce.product.model.Cart;
import com.ecommerce.product.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @GetMapping("/user/{userId}")
    public ResponseEntity<Cart> getCart(@PathVariable Long userId) {
        Cart cart = cartService.getOrCreateCart(userId);
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/user/{userId}/add-item")
    public ResponseEntity<Cart> addItemToCart(
            @PathVariable Long userId,
            @RequestBody AddToCartRequestDto request) {
        Cart cart = cartService.addItemToCart(userId, request.getProductId(), request.getQuantity());
        return ResponseEntity.status(HttpStatus.CREATED).body(cart);
    }

    @PutMapping("/user/{userId}/item")
    public ResponseEntity<Cart> updateCartItem(
            @PathVariable Long userId,
            @RequestBody UpdateCartItemRequestDto request) {
        Cart cart = cartService.updateCartItem(userId, request.getCartItemId(), request.getQuantity());
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/user/{userId}/item/{cartItemId}")
    public ResponseEntity<Cart> removeItemFromCart(
            @PathVariable Long userId,
            @PathVariable Long cartItemId) {
        Cart cart = cartService.removeItemFromCart(userId, cartItemId);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/user/{userId}/clear")
    public ResponseEntity<Cart> clearCart(@PathVariable Long userId) {
        Cart cart = cartService.clearCart(userId);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/{cartId}/user/{userId}")
    public ResponseEntity<Void> deleteCart(
            @PathVariable Long cartId,
            @PathVariable Long userId) {
        cartService.deleteCart(cartId, userId);
        return ResponseEntity.ok().build();
    }
}
