package com.fpstrends.ecommerce.repository;

import org.springframework.data.domain.Pageable;

import java.util.List;

public interface OrderRepositoryCustom {
    Double calculateTotalRevenue();

    Long countCompletedOrders();

    List<Object[]> findMostSoldProducts(Pageable pageable);
}
