package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.DTO.UserDTO;
import com.prod.facades.DTO.CartDTO;
import com.prod.facades.DTO.CartProductDTO;
import com.prod.facades.ICartFacade;
import com.prod.filters.JwtTokenService;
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
public class CartController extends Controller<CartDTO> {
    @Autowired
    private ICartFacade cartFacade;

    @GetMapping("/getCart")
    public ResponseEntity<ResponseObject<List<CartDTO>>> getCart(HttpServletRequest request) {
        try {
            UserDTO userDTO = getUser(request);
            AccountDTO accountDTO = getAccount(request);
            if (userDTO == null) {
                return notFoundUser();
            } else {
                ResponseObject<List<CartDTO>> res = cartFacade.getCartByUserId(userDTO.getId(), accountDTO);
                return ResponseEntity.ok().body(res);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseObject<List<CartDTO>>> updateCart(@RequestBody List<CartProductDTO> cartProductDTO,
                                                                           HttpServletRequest request) {
        try {
            UserDTO userDTO = getUser(request);
            if (userDTO == null) {
                return notFoundUser();
            } else {
                return ResponseEntity.ok().body(cartFacade.updateCartByUserId(cartProductDTO, userDTO.getId()));
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }

    @Override
    public ResponseEntity<ResponseObject<List<CartDTO>>> notOwners() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<CartDTO>>> serverErrors() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<CartDTO>>builder()
                        .message(SERVER_ERROR)
                        .build()
        );
    }

    private ResponseEntity<ResponseObject<List<CartDTO>>> notFoundUser() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<CartDTO>>builder()
                        .message(NOT_FOUND_USER)
                        .build()
        );
    }
}
