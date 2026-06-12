package com.ewallet.ewallet.controller;

import com.ewallet.ewallet.entity.Wallet;
import com.ewallet.ewallet.repository.WalletRepository;
import com.ewallet.ewallet.request.TransferRequest;
import com.ewallet.ewallet.response.TransactionResponse;
import com.ewallet.ewallet.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wallet")
public class WalletController {
    @Autowired
    private WalletService walletService;
    @PostMapping("/create")
    public Wallet createWallet(@RequestParam  String name){
        return walletService.createWallet(name);
    }
    @PostMapping("/add-money")
    public Wallet addMoney(@RequestParam Long wallet_id,
                           @RequestParam Double amount){
        return walletService.addAmount(wallet_id,amount);
    }
    @PostMapping("/transfer")
    public TransactionResponse transfer(@RequestBody TransferRequest transferRequest){
        return walletService.transfer(transferRequest);
    }
}

