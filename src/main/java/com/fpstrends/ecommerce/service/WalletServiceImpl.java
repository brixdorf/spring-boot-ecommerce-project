package com.fpstrends.ecommerce.service;

import com.fpstrends.ecommerce.exception.ResourceNotFoundException;
import com.fpstrends.ecommerce.model.Transaction;
import com.fpstrends.ecommerce.model.TransactionType;
import com.fpstrends.ecommerce.model.User;
import com.fpstrends.ecommerce.model.Wallet;
import com.fpstrends.ecommerce.repository.TransactionRepository;
import com.fpstrends.ecommerce.repository.UserRepository;
import com.fpstrends.ecommerce.repository.WalletRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final SequenceGeneratorService sequenceGeneratorService;

    public WalletServiceImpl(WalletRepository walletRepository, TransactionRepository transactionRepository, UserRepository userRepository, SequenceGeneratorService sequenceGeneratorService) {
        this.walletRepository = walletRepository;
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.sequenceGeneratorService = sequenceGeneratorService;
    }

    @Override
    public Wallet getWallet(String userEmail) {
        User user = userRepository.findByEmail(userEmail).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return walletRepository.findByUser_Id(user.getId()).orElseThrow(() -> new ResourceNotFoundException("Wallet not found"));
    }

    @Override
    public Wallet addMoney(String userEmail, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        Wallet wallet = getWallet(userEmail);
        wallet.setBalance(wallet.getBalance().add(amount));
        Wallet savedWallet = walletRepository.save(wallet);

        Transaction transaction = Transaction.builder().id(sequenceGeneratorService.generateSequence(Transaction.SEQUENCE_NAME)).wallet(savedWallet).type(TransactionType.CREDIT).amount(amount).description("Added money to wallet").timestamp(LocalDateTime.now()).build();
        transactionRepository.save(transaction);

        return savedWallet;
    }

    @Override
    public void debitWallet(Wallet wallet, BigDecimal amount, String description, Long referenceId) {
        if (wallet.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds in wallet");
        }

        wallet.setBalance(wallet.getBalance().subtract(amount));
        walletRepository.save(wallet);

        Transaction transaction = Transaction.builder().id(sequenceGeneratorService.generateSequence(Transaction.SEQUENCE_NAME)).wallet(wallet).type(TransactionType.DEBIT).amount(amount).description(description).referenceId(referenceId).timestamp(LocalDateTime.now()).build();
        transactionRepository.save(transaction);
    }

    @Override
    public void refundWallet(Wallet wallet, BigDecimal amount, String description, Long referenceId) {
        wallet.setBalance(wallet.getBalance().add(amount));
        walletRepository.save(wallet);

        Transaction transaction = Transaction.builder().id(sequenceGeneratorService.generateSequence(Transaction.SEQUENCE_NAME)).wallet(wallet).type(TransactionType.REFUND).amount(amount).description(description).referenceId(referenceId).timestamp(LocalDateTime.now()).build();
        transactionRepository.save(transaction);
    }

    @Override
    public Page<Transaction> getTransactions(String userEmail, Pageable pageable) {
        Wallet wallet = getWallet(userEmail);
        return transactionRepository.findByWallet_IdOrderByTimestampDesc(wallet.getId(), pageable);
    }
}
