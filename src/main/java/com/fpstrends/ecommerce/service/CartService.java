package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.dto.CartDto;

public interface CartService {
    CartDto.Response getCart(String userEmail);

    CartDto.Response addToCart(String userEmail, CartDto.Request request);

    CartDto.Response removeFromCart(String userEmail, Long cartItemId);

    void clearCart(String userEmail);
}
