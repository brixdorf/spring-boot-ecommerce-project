package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.dto.OrderDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    OrderDto.Response placeOrder(String userEmail);

    OrderDto.Response getOrder(Long orderId);

    Page<OrderDto.Response> getUserOrders(String userEmail, Pageable pageable);

    void cancelOrder(Long orderId);

    Page<OrderDto.Response> getAllOrders(Pageable pageable); // Admin
}
