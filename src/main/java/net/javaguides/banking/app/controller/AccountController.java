package net.javaguides.banking.app.controller;


import net.javaguides.banking.app.dto.AccountDto;
import net.javaguides.banking.app.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private AccountService accountService;

    public AccountController(AccountService acccountService) {
        this.accountService = acccountService;
    }

     //add account REST API
    @PostMapping
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }

    //get account REST API

    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id){
            AccountDto accountDto=accountService.getAccountById(id);
            return ResponseEntity.ok(accountDto);
    }
}
//31:36