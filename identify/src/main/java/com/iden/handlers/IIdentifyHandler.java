package com.iden.handlers;

import com.iden.DTO.DataChain;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
public interface IIdentifyHandler {
    IdentifyChain handlerRequest(DataChain chain);
}
