package com.iden.services;

import com.iden.models.Account;
import org.springframework.stereotype.Service;

@Service
public interface IRedisAccountService {
    void saveAccount(Account account);
}
