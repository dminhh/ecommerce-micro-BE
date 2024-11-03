package com.prod.services.caches;

import com.prod.models.products.Product;
import org.springframework.stereotype.Service;

@Service
public interface IEmailSender {
    void outOfProduct(String email, Product product);
    void lowQuantityProduct(String email, Product product, int quantity);
}
