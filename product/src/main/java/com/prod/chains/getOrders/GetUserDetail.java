package com.prod.chains.getOrders;

import com.prod.DTO.AccountDTO;
import com.prod.DTO.UserDTO;
import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.facades.DTO.OrderDTO;
import com.prod.services.caches.impl.RedisInfoService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
@Builder
public class GetUserDetail implements ChainHandler<OrderDTO> {
    private final RedisInfoService redisInfoService;
    @Override
    public Chain<OrderDTO> handle(ChainDataDTO<OrderDTO> chainDataDTO) {
        if (chainDataDTO.isSuccess()){
//            OrderDTO dto = chainDataDTO.getValue();
            //de xuat dua them userid len redis
//            UserDTO userDTO = new UserDTO();
//            AccountDTO accountDTO = redisInfoService.getUserByAccount();
//            dto.setUser_email(accountDTO.getEmail());
//            dto.setUser_id(userDTO.getId());
//            dto.setUser_name(userDTO.getFull_name());
            //thieu address
//            chainDataDTO.setValue(dto).setSuccess(true);
        }
        return new Chain<>(this);
    }
}
