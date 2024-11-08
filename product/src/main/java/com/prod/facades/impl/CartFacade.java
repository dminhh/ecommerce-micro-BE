package com.prod.facades.impl;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.chains.Chain;
import com.prod.chains.checkQuantityProduct.*;
import com.prod.facades.DTO.CartProductDTO;
import com.prod.facades.ICartFacade;
import com.prod.mappers.CartMapper;
import com.prod.models.carts.Cart;
import com.prod.models.carts.Cart_Product;
import com.prod.models.carts.Color_Size_Product;
import com.prod.models.products.Product;
import com.prod.services.caches.IEmailSender;
import com.prod.services.carts.*;
import com.prod.services.details.IDetailService;
import com.prod.services.details.IQuantityService;
import com.prod.services.products.IProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class CartFacade implements ICartFacade {
    @Autowired
    private ICartService cartService;
    @Autowired
    private ICartProductService cartProductService;
    @Autowired
    private IColorSizeProductService cspService;
    @Autowired
    private IProductService productService;
    @Autowired
    private IDetailService detailService;
    @Autowired
    private IQuantityService quantityService;
    @Autowired
    private ISmallQuantityService smallQuantityService;
    @Autowired
    private IEmailSender emailSender;
    @Autowired
    private ISizeService sizeService;
    @Autowired
    private IColorService colorService;
    @Autowired
    private CartMapper cartMapper;

    @Override
    public ResponseObject<List<CartProductDTO>> getCartByUserId(int userId, AccountDTO accountDTO) {
        try {
            Optional<Cart> cart = cartService.getCartByUserId(userId);
            if (cart.isPresent()) {
                List<Cart_Product> cspList = cartProductService.getCartProductsByCartId(cart.get().getId());
                if (cspList == null) {
                    return ResponseObject.<List<CartProductDTO>>builder()
                            .message("Gio hang trong")
                            .build();
                } else {
                    List<CartProductDTO> list = new ArrayList<>();
                    for (Cart_Product csp : cspList) {
                        list.add(alertEmptyQuantity(csp, accountDTO.getEmail()));
                    }
                    return ResponseObject.<List<CartProductDTO>>builder()
                            .data(list)
                            .message("Da tim thay gio hang")
                            .isSuccess(true)
                            .build();
                }
            } else {
                return ResponseObject.<List<CartProductDTO>>builder()
                        .message("Khong tim thay gio hang")
                        .build();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseObject.<List<CartProductDTO>>builder()
                    .message("Get Cart Products By Cart Id - Gap loi server")
                    .build();
        }
    }

    @Override
    public ResponseObject<List<Color_Size_Product>> getCSP(int cartId) {
        return null;
    }

    @Override
    public ResponseObject<List<CartProductDTO>> updateCartByUserId(List<CartProductDTO> cartProductDTO) {
        return null;
    }

    private CartProductDTO alertEmptyQuantity(Cart_Product cartProduct, String email) {
        Optional<Color_Size_Product> csp = cspService.getColorSizeProductById(cartProduct.getColor_size_product_id());
        if (csp.isPresent()) {
            ChainDataDTO<CartProductDTO> dataDTO = ChainDataDTO.<CartProductDTO>builder()
                    .value(CartProductDTO.builder()
                            .sizeId(csp.get().getSize_id())
                            .colorId(csp.get().getColor_id())
                            .productId(csp.get().getProduct_id())
                            .build())
                    .userEmail(email)
                    .build();
            Chain<CartProductDTO> chain = new Chain<CartProductDTO>()
                    .add(new GetSizeById(sizeService))
                    .add(new GetColorById(colorService))
                    .add(new GetCartProductById(productService))
                    .add(new GetSmallQuantityByCSPId(smallQuantityService, emailSender));
            chain.execute(dataDTO);
            if (dataDTO.isSuccess()){
                return dataDTO.getValue();
            } else {
                log.error(dataDTO.getMessage());
                return null;
            }
        } else {
            log.error("Khong tim thay id color size product");
            return null;
        }
    }
}
