package com.iden.handlers;

import com.iden.DTO.DataChain;
import com.iden.models.Account;
import com.iden.services.IAccountService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@Slf4j
public class ValidAccountHandler implements IIdentifyHandler{
    @Autowired
    private IAccountService accountService;
    @Override
    public IdentifyChain handlerRequest(DataChain chain) {
        Optional<Account> account = accountService.getAccountByEmail(chain.getEmail());
        if(account.isPresent()) {
            log.info("Found Account");
        } else {
            chain.setError(true);
            chain.setError("Not Found Account");
            chain.setResult(null);
        }
        return new IdentifyChain(this);
    }
}
