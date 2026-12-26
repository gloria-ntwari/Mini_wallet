//Bank Rules, fee calculation and transfer logic are implemented here
package com.bk.mini_wallet.controller;




import com.bk.mini_wallet.model.Account;
import com.bk.mini_wallet.model.TransferRequest;
import com.bk.mini_wallet.model.TransferResult;
import com.bk.mini_wallet.service.WalletService;
import org.springframework.boot.autoconfigure.pulsar.PulsarProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.Collection;
import java.util.UUID;


@RestController
public class WalletController {
    private final WalletService walletService;


    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }


    @GetMapping("/accounts")
    public Collection<Account> getAccounts() {
        return walletService.getAccounts();
    }


    @GetMapping("/accounts/{id}")
    public ResponseEntity<Account> getAccount(@PathVariable String id) {
        Account account = walletService.getAccount(id);
        if (account == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(account);
    }


    @PostMapping("/transfers")
    public ResponseEntity<TransferResult> transfer(@RequestBody TransferRequest body) {
        var request = new TransferRequest(UUID.randomUUID().toString(),
                body.getFrom(), body.getTo(), body.getAmount());
        TransferResult result = walletService.transfer(request);
        if (!result.isSuccess()) return ResponseEntity.badRequest().body(result);
        return ResponseEntity.ok(result);
    }


}
