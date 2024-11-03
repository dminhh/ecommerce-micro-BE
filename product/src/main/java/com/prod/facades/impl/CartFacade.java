package com.prod.facades.impl;

import com.common.DTO.ResponseObject;
import com.prod.DTO.ChainDataDTO;
import com.prod.chains.Chain;
import com.prod.chains.checkQuantityProduct.GetDetailByProductId;
import com.prod.chains.checkQuantityProduct.GetProductById;
import com.prod.chains.checkQuantityProduct.GetQuantityByDetailId;
import com.prod.facades.ICartFacade;
import com.prod.models.carts.Cart;
import com.prod.models.carts.Cart_Product;
import com.prod.models.carts.Color_Size_Product;
import com.prod.models.products.Product;
import com.prod.services.caches.IEmailSender;
import com.prod.services.carts.ICartProductService;
import com.prod.services.carts.ICartService;
import com.prod.services.carts.IColorSizeProductService;
import com.prod.services.details.IDetailService;
import com.prod.services.details.IQuantityService;
import com.prod.services.products.IProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    private IEmailSender emailSender;

    @Override
    public ResponseObject<List<Cart_Product>> getCartByUserId(int userId) {
        try {
            Optional<Cart> cart = cartService.getCartByUserId(userId);
            if (cart.isPresent()) {
                List<Cart_Product> cspList = cartProductService.getCartProductsByCartId(cart.get().getId());
                if (cspList == null) {
                    return ResponseObject.<List<Cart_Product>>builder()
                            .message("Gio hang trong")
                            .build();
                } else {
                    for (Cart_Product csp : cspList) {
                        alertEmptyQuantity(csp);
                    }
                    return ResponseObject.<List<Cart_Product>>builder()
                            .data(cspList)
                            .message("Da tim thay gio hang")
                            .isSuccess(true)
                            .build();
                }
            } else {
                return ResponseObject.<List<Cart_Product>>builder()
                        .message("Khong tim thay gio hang")
                        .build();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseObject.<List<Cart_Product>>builder()
                    .message("Get Cart Products By Cart Id - Gap loi server")
                    .build();
        }
    }

    @Override
    public ResponseObject<List<Color_Size_Product>> getCSP(int cartId) {
        return null;
    }

    private void alertEmptyQuantity(Cart_Product cartProduct) {
        Optional<Color_Size_Product> csp = cspService.getColorSizeProductById(cartProduct.getColor_size_product_id());
        if (csp.isPresent()) {
            ChainDataDTO<Product> dataDTO = ChainDataDTO.<Product>builder()
                    .value(
                            Product.builder()
                                    .id(csp.get().getProduct_id())
                                    .build()
                    )
                    .build();
            Chain<Product> chain = new Chain<Product>()
                    .add(new GetProductById(productService))
                    .add(new GetDetailByProductId(detailService))
                    .add(new GetQuantityByDetailId(quantityService, emailSender));
            chain.execute(dataDTO);
        }
    }
}
