package com.accounts.controller;

import com.accounts.domain.BankAccount;
import com.accounts.domain.Client;
import com.accounts.service.BankService;
import com.accounts.service.ClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.BatchMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Map;

@Controller
@Slf4j
@RequiredArgsConstructor
public class AccountsController {
    private final BankService bankService;
    private final ClientService clientService;

    @QueryMapping
    List<BankAccount> accounts(@Argument Float minBalance, @Argument Float maxBalance) {
        return bankService.getAccounts().stream().filter(e -> minBalance == null || e.getBalance() >= minBalance)
                .filter(e -> maxBalance == null || e.getBalance() <= maxBalance)
                .toList();
    }

    @QueryMapping
    BankAccount accountById(@Argument String accountId) {
        return bankService.getAccounts().stream().filter(e -> accountId.equals(e.getId())).findFirst().orElse(null);
    }

    @BatchMapping(field = "client")
    Map<BankAccount, Client> getClient(List<BankAccount> accounts) {
        log.info("Getting client for {} number of accounts", accounts.size());
        return clientService.getClients(accounts);
    }

}
