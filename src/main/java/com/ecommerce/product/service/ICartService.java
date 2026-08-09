package com.ecommerce.product.service;

import com.ecommerce.product.model.Cart;
import com.ecommerce.product.model.CartItem;

public interface ICartService {
    Cart getOrCreateCart(Long userId);
    Cart updateCart(Cart cart);
    void deleteCart(Long cartId, Long userId);
    Cart addItemToCart(Long userId, Long productId, Integer quantity);
    Cart removeItemFromCart(Long userId, Long cartItemId);
    Cart updateCartItem(Long userId, Long cartItemId, Integer quantity);
    Cart clearCart(Long userId);
}
