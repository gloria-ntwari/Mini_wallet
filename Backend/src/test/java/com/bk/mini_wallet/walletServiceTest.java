package com.bk.mini_wallet;


import com.bk.mini_wallet.model.Account;
import com.bk.mini_wallet.model.TransferRequest;
import com.bk.mini_wallet.service.WalletService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class walletServiceTest {
    private WalletService walletService;


    @BeforeEach
    void setUp() {
        walletService = new WalletService();
        walletService.addAccount(new Account("A", "Alice", 50000));
        walletService.addAccount(new Account("B", "Bob", 0));
    }


    @Test
    void feeStartsAbove10000AndRoundsDown() {
        assertEquals(0, walletService.calculateFee(10000));
        assertEquals(100, walletService.calculateFee(10001));
        assertEquals(199, walletService.calculateFee(19999));
    }


    @Test
    void senderPaysTheFee() {
        walletService.transfer(new TransferRequest("1", "A", "B", 20000));


        assertEquals(29800, walletService.getAccount("A").getBalance());
        assertEquals(20000, walletService.getAccount("B").getBalance());
        assertEquals(200, walletService.getTotalFees());
    }


    @Test
    void rejectsWhenFeeCannotBePaid() {
        var result = walletService.transfer(new TransferRequest("2", "A", "B", 50000));


        assertFalse(result.isSuccess());
        assertEquals(50000, walletService.getAccount("A").getBalance());
    }
}
