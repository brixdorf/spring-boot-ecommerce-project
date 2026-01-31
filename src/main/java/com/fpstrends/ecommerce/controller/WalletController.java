package com.fpstrends.ecommerce.controller;

import com.fpstrends.ecommerce.model.Transaction;
import com.fpstrends.ecommerce.model.Wallet;
import com.fpstrends.ecommerce.service.WalletService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @GetMapping
    public ResponseEntity<Wallet> getWallet(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(walletService.getWallet(userDetails.getUsername()));
    }

    @PostMapping("/add-money")
    public ResponseEntity<Wallet> addMoney(@AuthenticationPrincipal UserDetails userDetails, @RequestBody Map<String, BigDecimal> request) {
        BigDecimal amount = request.get("amount");
        return ResponseEntity.ok(walletService.addMoney(userDetails.getUsername(), amount));
    }

    @GetMapping("/transactions")
    public ResponseEntity<Page<Transaction>> getTransactions(@AuthenticationPrincipal UserDetails userDetails, Pageable pageable) {
        return ResponseEntity.ok(walletService.getTransactions(userDetails.getUsername(), pageable));
    }
}
