package com.prod.chains.createProduct;

import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.models.details.Detail;
import com.prod.models.details.Quantity;
import com.prod.models.products.Product;
import com.prod.services.details.IDetailService;
import com.prod.services.details.IQuantityService;
import com.prod.services.products.IProductService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
@AllArgsConstructor
@Builder
public class UpdateProduct extends AbstractProduct implements ChainHandler<ProductDTO> {
    private final IProductService productService;
    private final IDetailService detailService;
    private final IQuantityService quantityService;
    @Override
    public Chain<ProductDTO> handle(ChainDataDTO<ProductDTO> chainDataDTO) {
        if (chainDataDTO.isSuccess()){
            Optional<Product> _product = productService.getProductById(
                    chainDataDTO.getValue().getProductId()
            );
            if (_product.isEmpty())
                chainDataDTO.setMessage("Khong tim thay san pham")
                        .setSuccess(false);
            else {
                Detail detail = detailService.getDetailByProductId(_product.get().getId()).get();
                Quantity quantity = quantityService.getQuantityById(detail.getQuantity_id()).get();
                int value = quantity.getQuantity();
                int exist = getTotalQuantity(chainDataDTO.getValue());
                quantity.setQuantity(value);
                quantity.setSold(exist - value);
                quantity.setUpdate_at(LocalDateTime.now());
                quantityService.createQuantity(quantity);
            }
        }
        return new Chain<>(this);
    }
}
