package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.models.carts.Cart_Product;
import com.prod.models.carts.Color_Size_Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ICartFacade {
    ResponseObject<List<Cart_Product>> getCartByUserId(int userId);
    ResponseObject<List<Color_Size_Product>> getCSP(int cartId);
}
