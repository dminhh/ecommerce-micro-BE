package com.prod.utils;

import com.prod.facades.DTO.ImageDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.models.elk.ESProducts;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;
@Component
public class ConvertESToProductDTO {
    public ESProducts getES(ProductDTO dto){
        ESProducts products = new ESProducts();
        products.setDbId(dto.getProductId() + "");
        products.setTitle(dto.getTitle());
        products.setPrice(dto.getPrice());
        products.setImages(dto.getImages().stream()
                .map(ImageDTO::getUrl)
                .collect(Collectors.toList()));
        products.setDiscount(0);
        products.setRating(dto.getScore());
        products.setSold(dto.getSold());
        return products;
    }
}
