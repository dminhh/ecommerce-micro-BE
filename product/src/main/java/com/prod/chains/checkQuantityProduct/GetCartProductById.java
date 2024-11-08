package com.prod.chains.checkQuantityProduct;

import com.prod.chains.DTO.ChainDataDTO;
import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.facades.DTO.CartProductDTO;
import com.prod.models.products.Product;
import com.prod.services.products.IProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
@Component
@AllArgsConstructor
public class GetCartProductById implements ChainHandler<CartProductDTO> {
    private final IProductService productService;

    @Override
    public Chain<CartProductDTO> handle(ChainDataDTO<CartProductDTO> chainDataDTO) {
        if (!chainDataDTO.isSuccess()) {
            return new Chain<>(this);
        }
        Optional<Product> product = productService.getProductById(
                chainDataDTO.getValue().getProductId()
        );
        if (product.isPresent()) {
            CartProductDTO dto = chainDataDTO.getValue();
            dto.setProduct(product.get().getTitle());
            chainDataDTO.setValue(dto).setSuccess(true);
            return new Chain<>(this);
        } else {
            chainDataDTO.setMessage("Khong tim thay san pham");
            chainDataDTO.setSuccess(false);
            return new Chain<>(this);
        }
    }

}
