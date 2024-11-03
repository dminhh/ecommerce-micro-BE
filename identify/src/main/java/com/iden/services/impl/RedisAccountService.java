package com.iden.services.impl;

import com.common.services.IRedisService;
import com.iden.models.Account;
import com.iden.repositories.IAccountRepository;
import com.iden.services.IRedisAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Primary
public class RedisAccountService implements IRedisAccountService {
    @Autowired
    private IRedisService redisService;
    @Autowired
    private IAccountRepository accountRepository;
    @Override
    public void saveAccount() {
        List<Account> accounts = accountRepository.findAll();
        accounts.forEach(account -> {
            String key = "account_id:" + account.getId();
            String value = redisService.get(key);
            redisService.save(key, value);
        });
    }
}
