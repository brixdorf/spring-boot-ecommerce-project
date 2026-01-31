package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.model.Transaction;
import com.fpstrends.ecommerce.model.Wallet;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;

public interface WalletService {
    Wallet getWallet(String userEmail);

    Wallet addMoney(String userEmail, BigDecimal amount);

    void debitWallet(Wallet wallet, BigDecimal amount, String description, Long referenceId);

    void refundWallet(Wallet wallet, BigDecimal amount, String description, Long referenceId);

    Page<Transaction> getTransactions(String userEmail, Pageable pageable);
}
