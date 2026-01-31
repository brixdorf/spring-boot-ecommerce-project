package com.fpstrends.ecommerce.repository;

import com.fpstrends.ecommerce.model.Wallet;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WalletRepository extends MongoRepository<Wallet, Long> {
    Optional<Wallet> findByUser_Id(Long userId);
}
