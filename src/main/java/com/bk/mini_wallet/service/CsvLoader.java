//Reads the two CSV files and turns them into a Java object
package com.bk.mini_wallet.service;


import com.bk.mini_wallet.model.Account;
import com.bk.mini_wallet.model.TransferRequest;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;


@Component
public class CsvLoader {


    public List<Account> loadAccounts() throws IOException {
        return readRows("accounts.csv").stream()
                .map(c -> new Account(c[0], c[1], Long.parseLong(c[2])))
                .toList();
    }


    public List<TransferRequest> loadTransfers() throws IOException {
        return readRows("transfers.csv").stream()
                .map(c -> new TransferRequest(c[0], c[1], c[2], Long.parseLong(c[3])))
                .toList();
    }


    private List<String[]> readRows(String file) throws IOException {
        var stream = new ClassPathResource(file).getInputStream();
        try (var reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            return reader.lines()
                    .skip(1)
                    .filter(line -> !line.isBlank())
                    .map(line -> line.trim().split("\\s*,\\s*"))
                    .toList();
        }
    }
}
