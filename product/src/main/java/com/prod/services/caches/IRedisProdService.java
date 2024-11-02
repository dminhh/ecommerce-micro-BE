package com.prod.services.caches;

import com.prod.DTO.AccountDTO;
import org.springframework.stereotype.Service;

@Service
public interface IRedisProdService {
    AccountDTO getAccount(int accountId);
}
