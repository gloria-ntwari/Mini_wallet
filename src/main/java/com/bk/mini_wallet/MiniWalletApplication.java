package com.bk.mini_wallet;


import com.bk.mini_wallet.service.CsvLoader;
import com.bk.mini_wallet.service.WalletService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class MiniWalletApplication {


    public static void main(String[] args) {
        SpringApplication.run(MiniWalletApplication.class, args);
    }


    @Bean
    CommandLineRunner runBatch(CsvLoader loader, WalletService wallet) {
        return args -> {
            loader.loadAccounts().forEach(wallet::addAccount);
            var results = loader.loadTransfers().stream().map(wallet::transfer).toList();
            System.out.println("\n=== Final balances ===");
            wallet.getAccounts().forEach(a ->
                    System.out.println(a.getAccount_number() + "  " + a.getName() + "  " + a.getBalance()));


            System.out.println("\nTotal fees: " + wallet.getTotalFees());


            System.out.println("\n=== Rejected ===");
            results.stream().filter(r -> !r.isSuccess()).forEach(r ->
                    System.out.println(r.getId() + ": " + r.getMessage()));
        };
    }
}
