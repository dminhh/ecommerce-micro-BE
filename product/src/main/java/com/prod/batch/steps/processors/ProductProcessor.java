package com.prod.batch.steps.processors;

import com.prod.batch.DTO.ProductData;
import com.prod.models.products.Product;
import com.prod.services.products.IImageService;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProductProcessor implements ItemProcessor<ProductData, Product> {
    @Autowired
    private IImageService imageService;
    @Override
    public Product process(ProductData item) throws Exception {
        return getProduct(item);
    }
    private Product getProduct(ProductData data) {

        return Product.builder()
                .price(data.getPrice())
                .score(Math.floor(Math.random()*4+1))
                .title(data.getTitle())
                .build();
    }
}
