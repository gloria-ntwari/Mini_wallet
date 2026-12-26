//Bank rules are set here: checking transfers, charging the fee and updating balances
package com.bk.mini_wallet.service;


import com.bk.mini_wallet.model.*;
import org.springframework.stereotype.Service;


import java.util.*;


@Service
public class WalletService {
    private static final long FEE_THRESHOLD = 10000;
    private static final long FEE_PERCENT = 1;


    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private long totalFees = 0;


    public void addAccount(Account account) {
        accounts.put(account.getAccount_number(),account);
    }
    public Account getAccount(String account_number) {
        return accounts.get(account_number);
    }


    public  Collection<Account> getAccounts() {
        return accounts.values();
    }
    public long getTotalFees() {
        return totalFees;
    }
     public long calculateFee(long amount) {
        if(amount <= FEE_THRESHOLD) return 0;
        return amount * FEE_PERCENT / 100;
     }


    public synchronized TransferResult transfer(TransferRequest request) {
        Account sender = accounts.get(request.getFrom());
        Account receiver = accounts.get(request.getTo());
        long amount = request.getAmount();


        if(sender == null) return  reject(request, "Sender Account does not exist");
        if(receiver == null) return reject(request, "Receiver Account does not exist");
        if(amount<=0) return  reject(request, "Amount must be greater than Zero");
        if(sender == receiver) return reject(request, "Sender and receiver are the same");


        if(amount > sender.getBalance()) return reject(request, "Insufficient balance");
        long fee = calculateFee(amount);
        if (amount + fee > sender.getBalance()) return reject(request, "Insufficient balance for amount plus fee");


        sender.sub(amount + fee);
        receiver.add(amount);
        totalFees += amount;


        return new TransferResult(request.getId(), true, "Transfer successful", fee);


    }


    private TransferResult reject(TransferRequest request, String reason) {
        return new TransferResult(request.getId(), false, reason, 0L);
    }
}
