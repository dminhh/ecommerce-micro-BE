package com.iden.services;

import com.iden.models.Account;

import java.util.Optional;

public interface IAccountService {
    Optional<Account> getAccountById(int id);
    Optional<Account> getAccountByEmail(String email);
    boolean checkIfPhoneExist(String phone);
    Optional<Account> getAccountByUsername(String username);
    boolean createAccount(Account account);
    boolean delete(Account account);
}
