package net.javaguides.banking.app.service.impl;

import net.javaguides.banking.app.dto.AccountDto;
import net.javaguides.banking.app.entity.Account;
import net.javaguides.banking.app.mapper.AccountMapper;
import net.javaguides.banking.app.repository.AccountRepository;
import net.javaguides.banking.app.service.AccountService;
import org.springframework.stereotype.Service;
import java.util.Optional;
@Service
public class AccountServiceImpl  implements AccountService {
    private AccountRepository accountRepository;



    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
       Account account = AccountMapper.mapToAccount(accountDto);
       Account savedAccount=accountRepository.save(account);
       return AccountMapper.mapToAccountDto(savedAccount);


    }
    @Override
    public AccountDto getAccountById(Long id){
        Account account =accountRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("Account does not exist"));
                return AccountMapper.mapToAccountDto(account);

    }

}
