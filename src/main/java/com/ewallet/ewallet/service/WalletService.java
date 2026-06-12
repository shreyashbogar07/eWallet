package com.ewallet.ewallet.service;

import com.ewallet.ewallet.entity.Wallet;
import com.ewallet.ewallet.repository.WalletRepository;
import com.ewallet.ewallet.request.TransferRequest;
import com.ewallet.ewallet.response.TransactionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class WalletService {
    @Autowired
    private WalletRepository walletRepository;
    public Wallet createWallet(String name) {
        Wallet wallet = new Wallet();
        wallet.setName(name);
        wallet.setBalance(0.0);

        return walletRepository.save(wallet);
    }

    public Wallet addAmount(Long walletId, Double amount) {
        Wallet wallet = walletRepository.findById(walletId)
                .orElseThrow(()->new RuntimeException("Wallet Not Found"));
        wallet.setBalance(wallet.getBalance()+amount);
        return walletRepository.save(wallet);
    }
    @Transactional
    public TransactionResponse transfer(TransferRequest transferRequest) {
        Wallet sender = walletRepository.findById(transferRequest.getFromWallet())
                .orElseThrow(()->new RuntimeException("Sender Not Found!!"));

        Wallet receiver = walletRepository.findById(transferRequest.getToWallet())
                .orElseThrow(()->new RuntimeException("Receiver Not Found!!"));

//        if(receiver.getBalance() > 50000){
//            return "Transaction Blocked: High risk";
//        }
//        if(sender.getBalance() < transferRequest.getAmount()){
//            return "Insufficient Balance";
//        }

        if(sender.getBalance() < transferRequest.getAmount()){
            TransactionResponse response = new TransactionResponse();

            response.setTransactionId(UUID.randomUUID().toString());
            response.setStatus("Failed");
            response.setMessage("Insufficient Balance");
            response.setFromAccount(transferRequest.getFromWallet());
            response.setToAccount(transferRequest.getToWallet());
            response.setAmount(transferRequest.getAmount());
            response.setTimestamp(LocalDateTime.now());

            return response;
        }

        sender.setBalance(sender.getBalance() - transferRequest.getAmount());
        receiver.setBalance(sender.getBalance() + transferRequest.getAmount());

        walletRepository.save(sender);
        walletRepository.save(receiver);

        TransactionResponse response = new TransactionResponse();

        response.setTransactionId(UUID.randomUUID().toString());
        response.setFromAccount(transferRequest.getFromWallet());
        response.setToAccount(transferRequest.getToWallet());
        response.setAmount(transferRequest.getAmount());
        response.setStatus("Success");
        response.setMessage("Transfer Success");
        response.setTimestamp(LocalDateTime.now());

        return response;
    }
}
