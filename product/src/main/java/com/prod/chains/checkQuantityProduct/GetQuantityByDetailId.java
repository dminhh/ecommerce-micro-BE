package com.prod.chains.checkQuantityProduct;

import com.prod.DTO.ChainDataDTO;
import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.models.details.Quantity;
import com.prod.models.products.Product;
import com.prod.services.caches.IEmailSender;
import com.prod.services.details.IQuantityService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class GetQuantityByDetailId implements ChainHandler<Product> {
    private final IQuantityService quantityService;
    private final IEmailSender emailSender;
    @Override
    public Chain<Product> handle(ChainDataDTO<Product> chainDataDTO) {
        if(!chainDataDTO.isSuccess()) {
            return new Chain<>(this);
        }
        int quantity_id = Integer.parseInt(chainDataDTO.getMessage());
        Optional<Quantity> quantity = quantityService.getQuantityById(
                quantity_id
        );
        if(quantity.isPresent()) {
            if (quantity.get().getQuantity() == 0) {
                chainDataDTO.setMessage("Het_Hang")
                        .setSuccess(true);
                emailSender.outOfProduct(
                        chainDataDTO.getUserEmail(),
                        chainDataDTO.getValue()
                );
            } else if (quantity.get().getQuantity() <= 5) {
                chainDataDTO.setMessage("Gan_het_Hang:" + quantity.get().getQuantity())
                        .setSuccess(true);
                emailSender.lowQuantityProduct(
                        chainDataDTO.getUserEmail(),
                        chainDataDTO.getValue(),
                        quantity.get().getQuantity()
                );
            }
            return new Chain<>(this);
        } else {
            chainDataDTO.setMessage("Khong_tim_thay_so_luong_san_pham")
                    .setSuccess(false);
            return new Chain<>(this);
        }
    }
}
