package com.prod.chains.checkQuantityProduct;

import com.prod.DTO.ChainDataDTO;
import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.models.products.Product;
import com.prod.services.products.IProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
@AllArgsConstructor
public class GetProductById implements ChainHandler<Product> {
    private final IProductService productService;

    @Override
    public Chain<Product> handle(ChainDataDTO<Product> chainDataDTO) {
        if (!chainDataDTO.isSuccess()) {
            return new Chain<>(this);
        }
        Optional<Product> product = productService.getProductById(
                chainDataDTO.getValue().getId()
        );
        if (product.isPresent()) {
            chainDataDTO.setValue(product.get());
            return new Chain<>(this);
        } else {
            chainDataDTO.setMessage("Khong tim thay san pham");
            chainDataDTO.setSuccess(false);
            return new Chain<>(this);
        }
    }
}
