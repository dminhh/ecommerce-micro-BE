package com.iden.services.impl;

import com.common.services.IRedisService;
import com.common.utils.ConvertJson;
import com.iden.models.Account;
import com.iden.repositories.IAccountRepository;
import com.iden.services.IRedisAccountService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@Primary
public class RedisAccountService implements IRedisAccountService {
    @Autowired
    private IRedisService redisService;
    @Autowired
    private IAccountRepository accountRepository;
    @Autowired
    private ConvertJson convertJson;
    @Override
    public void saveAccount(Account account) {
        try {
            String key = "account_id:" + account.getId();
            String value = convertJson.convertToJson(account);
            redisService.save(key, value);
        } catch (Exception e) {
            log.error(e.getMessage());
        }

    }
}
