package com.iden.services.impl;

import com.iden.models.Account;
import com.iden.repositories.IAccountRepository;
import com.iden.services.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import static com.iden.repositories.IAccountRepository.Specs.*;

@Service
public class AccountService implements IAccountService {
    @Autowired
    private IAccountRepository accountRepository;
    @Override
    public Optional<Account> getAccountById(int id) {
        return accountRepository.findById(id);
    }

    @Override
    public Optional<Account> getAccountByEmail(String email) {
        return accountRepository.findOne(byEmail(email));
    }

    @Override
    public boolean checkIfPhoneExist(String phone) {
        return accountRepository.exists(byPhone(phone));
    }

    @Override
    public Optional<Account> getAccountByUsername(String username) {
        return accountRepository.findOne(byUsername(username));
    }

    @Override
    @Transactional
    public boolean createAccount(Account account) {
        Account account1 = accountRepository.save(account);
        return account1 != null;
    }

    @Override
    @Transactional
    public boolean delete(Account account) {
        int id = account.getId();
        accountRepository.delete(account);
        return !accountRepository.existsById(id);
    }
}
