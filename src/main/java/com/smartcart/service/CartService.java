package com.smartcart.service;

import com.smartcart.entity.Cart;
import com.smartcart.entity.User;

public interface CartService {
    Cart getOrCreateCart(User user);
    void addToCart(User user, Long productId, int quantity);
    void updateQuantity(Long cartItemId, int quantity);
    void removeItem(Long cartItemId);
    double getCartTotal(Cart cart);
}