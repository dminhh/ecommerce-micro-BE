package com.prod.chains.checkQuantityProduct;

import com.prod.DTO.ChainDataDTO;
import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.models.details.Detail;
import com.prod.models.products.Product;
import com.prod.services.details.IDetailService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class GetDetailByProductId implements ChainHandler<Product> {
    private final IDetailService detailService;
    @Override
    public Chain<Product> handle(ChainDataDTO<Product> chainDataDTO) {
        if(!chainDataDTO.isSuccess()) {
            return new Chain<>(this);
        }
        Optional<Detail> detail = detailService.getDetailByProductId(
                chainDataDTO.getValue().getId()
        );
        if (detail.isPresent()) {
            chainDataDTO.setMessage(String.valueOf(detail.get().getId()));
            return new Chain<>(this);
        } else {
            chainDataDTO.setMessage("Khong tim thay thong tin san pham");
            chainDataDTO.setSuccess(false);
            return new Chain<>(this);
        }
    }
}
