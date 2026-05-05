package com.re.thuchanh2.service;

import com.re.thuchanh2.model.entity.TransactionHistory;
import com.re.thuchanh2.model.entity.Wallet;
import com.re.thuchanh2.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;

@Service
public class WalletService {
    private final WalletRepository walletRepository;
    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }
    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {
        TransactionHistory from = walletRepository.findById(fromWalletId).orElseThrow();
        from.setBalance(from.getBalance().subtract(amount));
        walletRepository.save(from);
        throw new RuntimeException("Lỗi khi chuyển tiền");

    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("Log: " + message);
    }
}

