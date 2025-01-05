package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.common.controllers.ControllerUtil;
import com.prod.facades.DTO.ImageDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.facades.IProductFacade;
import com.prod.models.elk.ESProducts;
import com.prod.services.elk.IESProductService;
import com.prod.utils.ConvertESToProductDTO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/product-elk")
@AllArgsConstructor
@Slf4j
public class ESProductController {
    @Autowired
    private IESProductService iesProductService;
    @Autowired
    private IProductFacade productFacade;
    @Autowired
    private ConvertESToProductDTO esToProductDTO;

    @GetMapping("/sorted")
    public ResponseEntity<Object> getSortedProducts(@RequestParam("page") int page, @RequestParam("size") int size) {
        return ControllerUtil.ok(iesProductService.getSortedProducts(page, size));
//        return elkProductService.getSortedProducts(page, size);
    }

    @GetMapping("/insert")
    public boolean insert() {
        try {
            ResponseObject<Page<ProductDTO>> products = productFacade.getProducts(1, 10000, 0, 0, new ArrayList<>(), "id", "incr");
            Page<ProductDTO> pro = products.getData();
            List<ESProducts> elkProducts = new ArrayList<>();
            for (ProductDTO x : pro.getContent()) {
                ESProducts sampleProduct = esToProductDTO.getES(x);
                sampleProduct.setScore(1000);
                sampleProduct.setCreateAt(new Date());
                sampleProduct.setUpdateAt(new Date());
                elkProducts.add(sampleProduct);
            }
            return iesProductService.createListProduct(elkProducts);
        } catch (Exception e){
            log.error(e.getMessage());
            return false;
        }
    }
}
