package com.prod.controllers;

import com.common.DTO.ResponseObject;
import com.common.controllers.ControllerUtil;
import com.prod.facades.DTO.ImageDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.facades.IProductFacade;
import com.prod.models.elk.ElkProducts;
import com.prod.services.elk.impl.ElkProductService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/product-elk")
@AllArgsConstructor
public class ElkProductController {
    private final ElkProductService elkProductService;
    private final IProductFacade productFacade;
    @GetMapping("/sorted")
    public ResponseEntity<Object>  getSortedProducts(@RequestParam("page") int page, @RequestParam("size") int size) {
return ControllerUtil.ok(elkProductService.getSortedProducts(page, size));
//        return elkProductService.getSortedProducts(page, size);
    }
    @GetMapping("/insert")
    public boolean insert() {

        ResponseObject<Page<ProductDTO>> products= productFacade.getProducts(1, 10000, 0, 0, new ArrayList<>(), "id", "incr");
        Page<ProductDTO> pro=products.getData();
        List<ElkProducts> elkProducts=new ArrayList<>();
        for(ProductDTO x:pro.getContent()){
            ElkProducts sampleProduct = new ElkProducts();
            sampleProduct.setDbId(x.getProductId()+"");
            sampleProduct.setTitle(x.getTitle());
            sampleProduct.setPrice(x.getPrice());
            sampleProduct.setImages(x.getImages().stream()
                    .map(ImageDTO::getUrl) // Lấy thuộc tính url của từng Image
                    .collect(Collectors.toList()));
            sampleProduct.setDiscount(0);
            sampleProduct.setRating(x.getScore());
            sampleProduct.setScore(0);
            sampleProduct.setSold(x.getSold());
            sampleProduct.setCreateAt(new Date());
            sampleProduct.setUpdateAt(new Date());
            elkProducts.add(sampleProduct);
        }
//        ElkProducts sampleProduct = new ElkProducts();
//        sampleProduct.setDbId("prod-001");
//        sampleProduct.setTitle("Sample Product 1");
//        sampleProduct.setPrice(19.99);
//        sampleProduct.setImages(Arrays.asList("image1.jpg", "image2.jpg"));
//        sampleProduct.setDiscount(0.1);
//        sampleProduct.setRating(4.5);
//        sampleProduct.setScore(9.8);
//        sampleProduct.setSold(100);
//
//        // Gán thời gian tạo và cập nhật cho sản phẩm
//        sampleProduct.setCreateAt(new Date());
//        sampleProduct.setUpdateAt(new Date());
        return elkProductService.createListProduct(elkProducts);
    }
}
