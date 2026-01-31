package com.fpstrends.ecommerce.repository;

import com.fpstrends.ecommerce.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductRepositoryCustom {
    Page<Product> findByCriteria(String query, Double minPrice, Double maxPrice, Long categoryId, Pageable pageable);
}
