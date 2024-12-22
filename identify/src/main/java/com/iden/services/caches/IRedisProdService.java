package com.iden.services.caches;


import com.iden.DTO.AccountDTO;
import com.iden.DTO.UserDTO;
import org.springframework.stereotype.Service;

@Service
public interface IRedisProdService {
    AccountDTO getAccount(int accountId);
    UserDTO getUserByAccount(int accountId);
}
