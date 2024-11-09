package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.facades.IProductFacade;
import com.prod.filters.JwtTokenService;
import com.prod.services.caches.IRedisProdService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    @GetMapping("/all")
    public ResponseEntity<ResponseObject<Page<ProductDTO>>> getAllProducts(@RequestParam(defaultValue = "1") int page,
                                                                           @RequestParam(defaultValue = "10") int limit) {
        try {
            return ResponseEntity.ok().body(
                    productFacade.getProducts(page, limit)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrorP();
        }
    }
    @GetMapping("/byLabel")
    public ResponseEntity<ResponseObject<Page<ProductDTO>>> getAllProductsByLabel(@RequestParam(defaultValue = "1") int page,
                                                                                  @RequestParam(defaultValue = "10") int limit,
                                                                                  @RequestBody int labelId) {
        try {
            return ResponseEntity.ok().body(
                    productFacade.getProductsByLabelId(labelId, page, limit)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrorP();
        }
    }
    @GetMapping("/bySeason")
    public ResponseEntity<ResponseObject<Page<ProductDTO>>> getAllProductsBySeasonId(@RequestParam(defaultValue = "1") int page,
                                                                                  @RequestParam(defaultValue = "10") int limit,
                                                                                  @RequestBody int seasonId) {
        try {
            return ResponseEntity.ok().body(
                    productFacade.getProductsBySeasonId(seasonId, page, limit)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrorP();
        }
    }
    @GetMapping("/byCategory")
    public ResponseEntity<ResponseObject<Page<ProductDTO>>> getAllProductsByCategoryId(@RequestParam(defaultValue = "1") int page,
                                                                                  @RequestParam(defaultValue = "10") int limit,
                                                                                  @RequestBody int seasonId) {
        try {
            return ResponseEntity.ok().body(
                    productFacade.getProductsByCategoryId(seasonId, page, limit)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrorP();
        }
    }
    @GetMapping("/get")
    public ResponseEntity<ResponseObject<ProductDTO>> getProduct(@RequestBody int productId) {
        try {
            return ResponseEntity.ok().body(
                    productFacade.getProductById(productId)
            );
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

    private ResponseEntity<ResponseObject<Page<ProductDTO>>> serverErrorP(){
        return ResponseEntity.badRequest().body(
                ResponseObject.<Page<ProductDTO>>builder()
                        .message(SERVER_ERROR)
                        .build()
        );
    }
}
