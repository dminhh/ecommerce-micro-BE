package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.DTO.AccountDTO;
import com.prod.facades.DTO.SaleDTO;
import com.prod.facades.ISaleFacade;
import com.prod.models.products.Sale;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/sale")
public class SaleController extends Controller<Sale> {
    @Autowired
    private ISaleFacade saleFacade;
    @Override
    public ResponseEntity<ResponseObject<List<Sale>>> notOwners() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<Sale>>builder()
                        .message(NOT_OWNER)
                        .build()
        );
    }

    @Override
    public ResponseEntity<ResponseObject<List<Sale>>> serverErrors() {
        return ResponseEntity.badRequest().body(
                ResponseObject.<List<Sale>>builder()
                        .message(SERVER_ERROR)
                        .build()
        );
    }

    @PostMapping("/create")
    public ResponseEntity<ResponseObject<Sale>> createObject(@RequestBody SaleDTO data,
                                                             HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().toString().equals("ADMIN")) {
                return ResponseEntity.ok().body(
                        saleFacade.createSale(data)
                );
            } else return notOwner();
        } catch (Exception e) {
            return serverError(e);
        }
    }

    @PostMapping("/update")
    public ResponseEntity<ResponseObject<Sale>> updateObject(@RequestBody SaleDTO data,
                                                             HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().toString().equals("ADMIN")) {
                return ResponseEntity.ok().body(
                        saleFacade.updateSaleProduct(data)
                );
            } else return notOwner();
        } catch (Exception e) {
            return serverError(e);
        }
    }

    @GetMapping("/delete")
    public ResponseEntity<ResponseObject<Sale>> deleteObject(@RequestBody SaleDTO data,
                                                             HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().toString().equals("ADMIN")) {
                return ResponseEntity.ok().body(
                        saleFacade.deleteSaleById(data)
                );
            } else return notOwner();
        } catch (Exception e) {
            return serverError(e);
        }
    }

    @GetMapping("/get")
    public ResponseEntity<ResponseObject<Sale>> getObjectById(SaleDTO data, HttpServletRequest request) {
        try {
            AccountDTO accountDTO = getAccount(request);
            if (accountDTO == null) return accountNotFound();
            if (accountDTO.getRole().toString().equals("ADMIN")) {
                return ResponseEntity.ok().body(
                        saleFacade.getSaleById(data)
                );
            } else return notOwner();
        } catch (Exception e) {
            return serverError(e);
        }
    }

    @GetMapping("/bySeasonId")
    public ResponseEntity<ResponseObject<List<Sale>>> getAllSalesBySeasonId(@RequestBody SaleDTO saleDTO) {
        try {
                return ResponseEntity.ok().body(
                        saleFacade.getAllSalesBySeasonId(saleDTO)
                );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }

    @GetMapping("/inPass")
    public ResponseEntity<ResponseObject<List<Sale>>> getAllSalesInPass() {
        try {
            return ResponseEntity.ok().body(
                    saleFacade.getAllSalesInPass()
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @GetMapping("/inFuture")
    public ResponseEntity<ResponseObject<List<Sale>>> getAllSalesInFuture(){
        try {
            return ResponseEntity.ok().body(
                    saleFacade.getAllSalesInFuture()
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @GetMapping("/between")
    public ResponseEntity<ResponseObject<List<Sale>>> getAllSalesBetweenDate(SaleDTO saleDTO){
        try {
            return ResponseEntity.ok().body(
                    saleFacade.getAllSalesBetweenDate(saleDTO)
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
    @GetMapping("/now")
    public ResponseEntity<ResponseObject<List<Sale>>> getAllSalesByNow(){
        try {
            return ResponseEntity.ok().body(
                    saleFacade.getAllSalesByNow()
            );
        } catch (Exception e) {
            log.error(e.getMessage());
            return serverErrors();
        }
    }
}
