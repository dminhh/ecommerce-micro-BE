package com.prod.services.products;

import com.prod.models.products.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface IProductService {
    //create
    Product createProduct(Product product);
    List<Product> createProducts(List<Product> products);
    //read
    Optional<Product> getProductById(int id);
    List<Product> getProductsByTitle(String title);
    List<Product> getProducts();
    List<Product> getProductsByScore(double score);
    List<Product> getProductsByScoreAndTitle(String name, double score);
    List<Product> getProductsByPriceRange(long lower, long upper);
    List<Product> getProductsByPriceRangeAndTitle(String name, long lower, long upper);
    List<Product> getProductsByPriceGreaterThan(long price);
    List<Product> getProductsByPriceLessThan(long price);
    //update
    Product updateProduct(Product product);
    //delete
    void deleteProduct(int id);

}
