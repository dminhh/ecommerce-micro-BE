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
                    Cart_Product cartProduct;
                    Optional<Cart_Product> cp = cartProductService.getCartProductByCSPId(chainDataDTO.getValue().getCspId());
                    if (cp.isPresent()) {
                        cp.get().setQuantity(chainDataDTO.getValue().getQuantity());
                        cp.get().setUpdate_at(LocalDateTime.now());
                        cartProduct = cartProductService.createCartProduct(cp.get());

                    } else {
                        Optional<Cart> cart = cartService.getCartByUserId(chainDataDTO.getUserId());
                        cartProduct = cartProductService.createCartProduct(
                                Cart_Product.builder()
                                        .quantity(chainDataDTO.getValue().getQuantity())
                                        .cart_id(cart.get().getId())
                                        .color_size_product_id(chainDataDTO.getValue().getCspId())
                                        .build()
                        );
                    }
                    CartDTO cartDTO = chainDataDTO.getValue();
                    cartDTO.setCart_product_id(cartProduct.getId());
                    chainDataDTO.setValue(cartDTO).setSuccess(true);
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
