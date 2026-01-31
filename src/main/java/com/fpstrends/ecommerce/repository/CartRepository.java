package com.fpstrends.ecommerce.repository;

import com.fpstrends.ecommerce.model.Cart;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends MongoRepository<Cart, Long> {
    Optional<Cart> findByUser_Id(Long userId);
}
