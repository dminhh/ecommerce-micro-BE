package com.prod.chains.getProducts;

import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.models.details.Detail;
import com.prod.services.details.IDetailService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class GetDetailByProdId implements ChainHandler<ProductDTO> {
    private final IDetailService detailService;
    @Override
    public Chain<ProductDTO> handle(ChainDataDTO<ProductDTO> chainDataDTO) {
        if (chainDataDTO.isSuccess()){
            Optional<Detail> _detail = detailService.getDetailByProductId(
                    chainDataDTO.getValue().getProductId()
            );
            if (_detail.isPresent()){
                ProductDTO dto = chainDataDTO.getValue();
                changeData(dto, _detail.get());
                chainDataDTO.setValue(dto)
                        .setSuccess(true);
            }
//            else {
//                chainDataDTO.setMessage("Khong tim thay detail")
//                        .setSuccess(false);
//            }
        }
        return new Chain<>(this);
    }
    private void changeData(ProductDTO dto, Detail detail){
        dto.setCategory(detail.getCategory_id());
        dto.setSeason_id(detail.getSeason_id());
    }
}
