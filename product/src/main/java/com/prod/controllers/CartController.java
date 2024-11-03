package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.UserDTO;
import com.prod.facades.ICartFacade;
import com.prod.filters.JwtTokenService;
import com.prod.models.carts.Cart_Product;
import com.prod.services.caches.IRedisProdService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    @Autowired
    private ICartFacade cartFacade;
    @Autowired
    private JwtTokenService jwtTokenService;
    @Autowired
    private IRedisProdService redisProdService;
    @GetMapping("/getCart")
    public ResponseEntity<ResponseObject<List<Cart_Product>>> getCart(HttpServletRequest request) {
        try {
            String JWT = jwtTokenService.getToken(request);
            int account_id = jwtTokenService.getAccountId(JWT);
            UserDTO userDTO = redisProdService.getUserByAccount(account_id);
            if(userDTO == null) {
                return ResponseEntity.badRequest().body(
                        ResponseObject.<List<Cart_Product>>builder()
                                .message("Khong tim thay thong tin nguoi dung")
                                .build()
                );
            } else {
                ResponseObject<List<Cart_Product>> res = cartFacade.getCartByUserId(userDTO.getId());
                return ResponseEntity.ok().body(res);
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                    ResponseObject.<List<Cart_Product>>builder()
                            .message("Gap loi server")
                            .build()
            );
        }
    }
//    @PostMapping("/getCSP")
//    public ResponseEntity<ResponseObject<List<Color_Size_Product>>> getCSP(@RequestBody HttpServletRequest request) {}
}
