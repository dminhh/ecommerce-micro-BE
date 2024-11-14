package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.SaleDTO;
import com.prod.facades.ISaleFacade;
import com.prod.models.products.Sale;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/sale")
public class SaleController extends Controller<Sale> implements IController<Sale, SaleDTO> {
    @Autowired
    private ISaleFacade saleFacade;
    @Override
    public ResponseEntity<ResponseObject<List<Sale>>> notOwners() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<Sale>>> serverErrors() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<Sale>> createObject(SaleDTO data, HttpServletRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<Sale>> updateObject(SaleDTO data, HttpServletRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<Boolean>> deleteObject(SaleDTO data, HttpServletRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<Sale>> getObjectById(SaleDTO data, HttpServletRequest request) {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<Sale>>> getAllObjects() {
        return null;
    }

    @Override
    public ResponseEntity<ResponseObject<List<Sale>>> getAllObjectsByName(String name, HttpServletRequest request) {
        return null;
    }
}
