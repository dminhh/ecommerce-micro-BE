package com.prod.chains.getProducts;

import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.models.products.Label;
import com.prod.models.products.Label_Product;
import com.prod.services.products.ILabelProductService;
import com.prod.services.products.ILabelService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
@Builder
public class GetLabelByProdId implements ChainHandler<ProductDTO> {
    private final ILabelService labelService;
    private final ILabelProductService labelProductService;
    @Override
    public Chain<ProductDTO> handle(ChainDataDTO<ProductDTO> chainDataDTO) {
        if(chainDataDTO.isSuccess()){
            Optional<Label_Product> _label = labelProductService.getLabelProductById(
                    chainDataDTO.getValue().getProductId()
            );
            if (_label.isPresent()){
                Optional<Label> label = labelService.getLabelById(_label.get().getLabel_id());
                ProductDTO dto = chainDataDTO.getValue();
                changeData(dto, label.get());
                chainDataDTO
                        .setValue(dto)
                        .setSuccess(true);
            } else chainDataDTO
                    .setMessage("Khong tim thay label")
                    .setSuccess(false);
        }
        return new Chain<>(this);
    }
    public void changeData(ProductDTO dto, Label labelProduct){
        dto.setLabel(labelProduct.getName());
    }
}
