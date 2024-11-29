package com.prod.chains.createOrder;

import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.facades.DTO.CSPCartDTO;
import com.prod.models.orders.Order_Product;
import com.prod.services.orders.IOrderProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CreateOrderProductIfTrue implements ChainHandler<CSPCartDTO> {
    private final IOrderProductService orderProductService;
    @Override
    public Chain<CSPCartDTO> handle(ChainDataDTO<CSPCartDTO> chainDataDTO) {
        if (chainDataDTO.isSuccess()) {
            CSPCartDTO dto = chainDataDTO.getValue();
            orderProductService.createOrderProduct(
                    Order_Product.builder()
                            .order_id(dto.getOrder_id())
                            .cart_product_id(dto.getCart_product_id())
                            .total(dto.getQuantity() * dto.getPrice())
                            .build()
            );
        }
        return new Chain<>(this);
    }
}
