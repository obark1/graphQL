package com.accounts.service;

import com.accounts.domain.BankAccount;
import com.accounts.domain.Client;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ClientService {
    public Map<BankAccount, Client> getClients(List<BankAccount> accounts) {

        List<Client> clients = Arrays.asList(
                new Client("C100", "A100", "aaaa", "bbb", "cccc"),
                new Client("C200", "A101", "1111", "222", "333"),
                new Client("C300", "A102", "ppp", "qqq", "rrrr")
        );

        Map<String, Client> accountIdToClient = clients.stream().collect(Collectors.toMap(Client::getAccountId, Function.identity()));

        Map<BankAccount, Client> collect = new HashMap<>();
        for (BankAccount account : accounts) {
            collect.put(account, accountIdToClient.get(account.getId()));
        }

        return collect;
    }
}
