package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.DTO.UserDTO;
import com.prod.facades.DTO.CartProductDTO;
import com.prod.facades.ICartFacade;
import com.prod.filters.JwtTokenService;
import com.prod.models.carts.Cart_Product;
import com.prod.models.carts.Color_Size_Product;
import com.prod.services.caches.IRedisProdService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/cart")
public class CartController extends IController<CartProductDTO> {
    @Autowired
    private ICartFacade cartFacade;
    @Autowired
    private JwtTokenService jwtTokenService;
    @Autowired
    private IRedisProdService redisProdService;

    @GetMapping("/getCart")
    public ResponseEntity<ResponseObject<List<CartProductDTO>>> getCart(HttpServletRequest request) {
        try {
            UserDTO userDTO = getUser(request);
            AccountDTO accountDTO = getAccount(request);
            if (userDTO == null) {
                return notFoundUser();
            } else {
                ResponseObject<List<CartProductDTO>> res = cartFacade.getCartByUserId(userDTO.getId(), accountDTO);
                return ResponseEntity.ok().body(res);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseObject<List<CartProductDTO>>> updateCart(@RequestBody List<CartProductDTO> cartProductDTO,
                                                                           HttpServletRequest request) {
        try {
            UserDTO userDTO = getUser(request);
            if (userDTO == null) {
                return notFoundUser();
            } else {
                return ResponseEntity.ok().body(cartFacade.updateCartByUserId(cartProductDTO));
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }

    @Override
    public ResponseEntity<ResponseObject<List<CartProductDTO>>> notOwners() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<CartProductDTO>>> serverErrors() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<CartProductDTO>>builder()
                        .message(SERVER_ERROR)
                        .build()
        );
    }

    private ResponseEntity<ResponseObject<List<CartProductDTO>>> notFoundUser() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<CartProductDTO>>builder()
                        .message(NOT_FOUND_USER)
                        .build()
        );
    }
}
