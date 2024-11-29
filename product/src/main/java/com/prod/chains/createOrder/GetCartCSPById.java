package com.prod.chains.createOrder;

import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.facades.DTO.CSPCartDTO;
import com.prod.models.carts.Cart_Product;
import com.prod.services.carts.ICartProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class GetCartCSPById implements ChainHandler<CSPCartDTO> {
    private final ICartProductService cartProductService;
    @Override
    public Chain<CSPCartDTO> handle(ChainDataDTO<CSPCartDTO> chainDataDTO) {
        if (chainDataDTO.isSuccess()) {
            CSPCartDTO dto = chainDataDTO.getValue();
            Optional<Cart_Product> cartProduct = cartProductService.getCartProductById(dto.getCart_product_id());
            if (cartProduct.isPresent()) {
                dto.setCsp_id(cartProduct.get().getColor_size_product_id());
                dto.setQuantity(cartProduct.get().getQuantity());
                dto.setCart_id(cartProduct.get().getCart_id());
                chainDataDTO
                        .setValue(dto)
                        .setSuccess(true);
            } else {
                chainDataDTO
                        .setMessage("Khong tim thay san pham trong gio hang")
                        .setSuccess(false);
            }
        }
        return new Chain<>(this);
    }
}
