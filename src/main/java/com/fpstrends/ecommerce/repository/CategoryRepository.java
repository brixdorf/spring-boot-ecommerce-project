package com.fpstrends.ecommerce.repository;

import com.fpstrends.ecommerce.model.Category;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends MongoRepository<Category, Long> {
    boolean existsByName(String name);
}
