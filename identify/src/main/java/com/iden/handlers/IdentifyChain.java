package com.iden.handlers;

import com.iden.DTO.DataChain;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@NoArgsConstructor
@AllArgsConstructor
public class IdentifyChain {
    @Autowired
    private IIdentifyHandler iIdentifyHandler;
    private final List<IIdentifyHandler> identifyHandlers = new ArrayList<>();

    public void handler(DataChain chain) {
        identifyHandlers.forEach(h -> h.handler(chain));
    }

    public IdentifyChain setHandler(IIdentifyHandler identifyHandler) {
        this.identifyHandlers.add(identifyHandler);
        identifyHandlers.add(identifyHandler);
        return this;
    }
}
