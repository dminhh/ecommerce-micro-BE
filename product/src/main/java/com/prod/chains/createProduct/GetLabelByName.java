package com.prod.chains.createProduct;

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

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
@Builder
public class GetLabelByName implements ChainHandler<ProductDTO> {
    private final ILabelService labelService;
    private final ILabelProductService labelProductService;
    @Override
    public Chain<ProductDTO> handle(ChainDataDTO<ProductDTO> chainDataDTO) {
        if (chainDataDTO.isSuccess()) {
            List<Label_Product> labelProducts = labelProductService.getLabelProductsByProductId(
                    chainDataDTO.getValue().getProductId()
            );
            if (labelProducts.isEmpty()) {

            } else {
                
            }
        }
        return new Chain<>(this);
    }
}
