package net.javaguides.banking.app.service.impl;

import net.javaguides.banking.app.dto.AccountDto;
import net.javaguides.banking.app.entity.Account;
import net.javaguides.banking.app.mapper.AccountMapper;
import net.javaguides.banking.app.repository.AccountRepository;
import net.javaguides.banking.app.service.AccountService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@SuppressWarnings("unused")
public class AccountServiceImpl  implements AccountService {
    private final AccountRepository accountRepository;



    @SuppressWarnings("unused")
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

    @Override
    public AccountDto deposit(Long id, double amount) {
        Account account =accountRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("Account does not exist"));

        double total=account.getBalance()+amount;
        account.setBalance(total);
        Account savedAccount=accountRepository.save(account);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account =accountRepository
                .findById(id)
                .orElseThrow(()->new RuntimeException("Account does not exist"));

        if(account.getBalance()<amount){
            throw new RuntimeException("Insufficient balance");
        }
        double total=account.getBalance()-amount;
        account.setBalance(total);
        Account savedAccount=accountRepository.save(account);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> accounts=accountRepository.findAll();
        return accounts.stream().map(AccountMapper::mapToAccountDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteAccount(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new RuntimeException("Account does not exist");
        }
        accountRepository.deleteById(id);
    }
}
