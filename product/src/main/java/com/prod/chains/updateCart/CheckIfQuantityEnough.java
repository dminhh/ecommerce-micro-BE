package com.prod.chains.updateCart;

import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.facades.DTO.CartDTO;
import com.prod.facades.DTO.CartProductDTO;
import com.prod.models.carts.Cart;
import com.prod.models.carts.Cart_Product;
import com.prod.models.carts.Small_Quantity;
import com.prod.services.carts.ICartProductService;
import com.prod.services.carts.ICartService;
import com.prod.services.carts.ISmallQuantityService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class CheckIfQuantityEnough implements ChainHandler<CartDTO> {
    private final ISmallQuantityService smallQuantityService;
    private final ICartProductService cartProductService;
    private final ICartService cartService;

    @Override
    public Chain<CartDTO> handle(ChainDataDTO<CartDTO> chainDataDTO) {
        if (chainDataDTO.isSuccess()) {
            Optional<Small_Quantity> sm = smallQuantityService.getByCSProductId(chainDataDTO.getValue().getCspId());
            if (sm.isPresent()) {
                if (sm.get().getQuantity() > chainDataDTO.getValue().getQuantity()) {
                    CartDTO dto = chainDataDTO.getValue();
                    List<Cart_Product> cp = cartProductService.getCartProductsByCartId(chainDataDTO.getCartId());
                    if (!cp.isEmpty()) {
                        for (Cart_Product c : cp) {
                            if (c.getColor_size_product_id() == dto.getCspId()) {
                                c.setQuantity(dto.getQuantity());
                                c.setUpdate_at(LocalDateTime.now());
                                cartProductService.createCartProduct(
                                        Cart_Product.builder()
                                                .id(c.getId())
                                                .quantity(dto.getQuantity())
                                                .color_size_product_id(dto.getCspId())
                                                .build()
                                );
                                dto.setQuantity(c.getQuantity());
                                dto.setCart_product_id(c.getId());
                                chainDataDTO.setValue(dto).setSuccess(true);
                            } else {
                                Cart_Product cart_product = cartProductService.createCartProduct(
                                        Cart_Product.builder()
                                                .quantity(dto.getQuantity())
                                                .cart_id(chainDataDTO.getCartId())
                                                .color_size_product_id(dto.getCspId())
                                                .build()
                                );
                                dto.setCart_product_id(cart_product.getId());
                                chainDataDTO.setValue(dto).setSuccess(true);
                            }
                        }
                    } else {
                        Cart_Product cart_product = cartProductService.createCartProduct(
                                Cart_Product.builder()
                                        .quantity(chainDataDTO.getValue().getQuantity())
                                        .cart_id(chainDataDTO.getCartId())
                                        .color_size_product_id(chainDataDTO.getValue().getCspId())
                                        .build()
                        );
                        dto.setCart_product_id(cart_product.getId());
                        chainDataDTO.setValue(dto).setSuccess(true);
                    }
                } else {
                    chainDataDTO.setMessage("So luong trong kho khong du")
                            .setSuccess(false);
                }
            } else {
                chainDataDTO.setMessage("Khong tim thay so luong san pham trong kho")
                        .setSuccess(false);
            }
        }
        return new Chain<>(this);
    }
}
