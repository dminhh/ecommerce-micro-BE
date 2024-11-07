package com.prod.chains.createProduct;

import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.models.products.Image;
import com.prod.services.products.IImageService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CreateImages implements ChainHandler<ProductDTO> {
    private final IImageService imageService;
    @Override
    public Chain<ProductDTO> handle(ChainDataDTO<ProductDTO> chainDataDTO) {
        if (chainDataDTO.isSuccess()){
            chainDataDTO.getValue().getImages().forEach(
                    i -> imageService.createImage(
                            Image.builder()
                                    .name(i.getName())
                                    .src(i.getUrl())
                                    .type(i.getTypeImage())
                                    .product_id(chainDataDTO.getValue().getProductId())
                                    .build()
                    )
            );
            chainDataDTO.setSuccess(true);
        }
        return new Chain<>(this);
    }
}
