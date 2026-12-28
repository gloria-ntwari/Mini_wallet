//One Customer account
package com.bk.mini_wallet.model;

public class Account {
    private final String account_number;
    private final String name;
    private long balance;

    public Account(String account_number, String name, long balance) {
        this.account_number = account_number;
        this.name = name;
        this.balance = balance;
    }
     public String getAccount_number() { return account_number; }
     public String getName() { return name; }
     public long getBalance() { return balance; }


    public void add(long amount) {
        balance += amount;
    }
    public void sub(long amount) {
        balance -= amount;
    }

}
