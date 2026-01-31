package com.fpstrends.ecommerce.repository;

import com.fpstrends.ecommerce.model.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepository extends MongoRepository<Transaction, Long> {
    Page<Transaction> findByWallet_IdOrderByTimestampDesc(Long walletId, Pageable pageable);
}
