package com.infor.services;

import com.infor.DTO.AccountDTO;
import org.springframework.stereotype.Service;

@Service
public interface IRedisInfoService {
    AccountDTO getAccount(int account_id);
}
