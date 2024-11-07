package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.DTO.UserDTO;
import com.prod.facades.DTO.LabelDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.facades.IProductFacade;
import com.prod.filters.JwtTokenService;
import com.prod.models.products.Label;
import com.prod.models.products.Product;
import com.prod.services.caches.IRedisProdService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/product")
public class ProductController extends IController<ProductDTO>{
    @Autowired
    private IProductFacade productFacade;
    @Autowired
    private JwtTokenService jwtTokenService;
    @Autowired
    private IRedisProdService redisProdService;
    @PostMapping("/create")
    public ResponseEntity<ResponseObject<ProductDTO>> createProduct(@RequestBody ProductDTO productDTO, HttpServletRequest request) {
        try {
            String JWT = jwtTokenService.getToken(request);
            int account_id = jwtTokenService.getAccountId(JWT);
            AccountDTO accountDTO = redisProdService.getAccount(account_id);
            if(accountDTO == null) {
                return ResponseEntity.badRequest().body(
                        ResponseObject.<ProductDTO>builder()
                                .message(NOT_FOUND_ACCOUNT)
                                .build()
                );
            }
            if(accountDTO.getRole().getName().equals("OWNER")) {
                return ResponseEntity.ok().body(productFacade.createProduct(productDTO));
            } else {
                return notOwner();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverError();
        }
    }

    @Override
    public ResponseEntity<ResponseObject<List<ProductDTO>>> notOwners() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<ProductDTO>>> serverErrors() {
        return null;
    }
}
