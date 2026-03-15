package net.javaguides.banking.app.service;

import net.javaguides.banking.app.dto.AccountDto;
import net.javaguides.banking.app.entity.Account;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);

    AccountDto getAccountById(Long id);
}
