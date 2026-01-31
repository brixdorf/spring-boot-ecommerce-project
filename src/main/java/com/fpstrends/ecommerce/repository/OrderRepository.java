package com.fpstrends.ecommerce.repository;

import com.fpstrends.ecommerce.model.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends MongoRepository<Order, Long>, OrderRepositoryCustom {
    Page<Order> findByUser_IdOrderByOrderDateDesc(Long userId, Pageable pageable);
}
