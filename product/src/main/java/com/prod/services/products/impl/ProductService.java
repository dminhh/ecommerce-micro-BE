package com.prod.services.products.impl;

import com.prod.JPARepositories.products.ProductRepository;
import com.prod.models.products.Product;
import com.prod.services.ServicePage;
import com.prod.services.products.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

import static com.prod.JPARepositories.products.ProductRepository.Specs.*;

@Service
public class ProductService extends ServicePage<Product> implements IProductService {
    @Autowired
    private ProductRepository productRepository;
    @Override
    public Product createProduct(Product product) {
        if (product.getCreate_at() != product.getUpdate_at()) {
            product.setUpdate_at(LocalDateTime.now());
        }
        return productRepository.save(product);
    }

    @Override
    public List<Product> createProducts(List<Product> products) {
        return productRepository.saveAll(products);
    }

    @Override
    public Optional<Product> getProductById(int id) {
        return productRepository.findById(id);
    }

    @Override
    public List<Product> getProductsByTitle(String title) {
        return productRepository.findAll(byTitle(title));
    }

    @Override
    public Page<Product> findProducts(String key, int page, int size, String sortField, String sortDirection) {
        Set<String> keys = new HashSet<>(Arrays.asList(key.split(" ")));
        StringBuilder sb = new StringBuilder();
        keys.forEach(k -> sb.append(k).append(" "));
        key = sb.toString().trim();
        Specification<Product> productSpecification = Specification.where(null);
            Specification<Product> keySpecs = Specification.where(
//                    byTitle(k)
                    byKey(key))
                    .or(byDesLike(key));
        Pageable pageable = getPage(page, size, sortDirection, "id");
        return productRepository.findAll(productSpecification, pageable);
    }

    @Override
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @Override
    public Page<Product> getProductsByPage(int page, int size, String sortField, String sortDirect) {
        Pageable pageable = PageRequest.of(page - 1, size, getSortDirect(sortDirect), sortDirect);
        return productRepository.findAll(pageable);
    }


    @Override
    public List<Product> getProductsByScore(double score) {
        return productRepository.findAll(byScore(score));
    }

    @Override
    public List<Product> getProductsByScoreAndTitle(String name, double score) {
        return productRepository.findAll(byScoreAndByTitle(name, score));
    }

    @Override
    public List<Product> getProductsByPriceRange(long lower, long upper) {
        return productRepository.findAll(byPriceInRange(lower, upper));
    }

    @Override
    public List<Product> getProductsByPriceRangeAndTitle(String name, long lower, long upper) {
        return productRepository.findAll(byPriceInRangeAndByTitle(lower, upper, name));
    }

    @Override
    public List<Product> getProductsByPriceGreaterThan(long price) {
        return productRepository.findAll(byPriceGreater(price));
    }

    @Override
    public List<Product> getProductsByPriceLessThan(long price) {
        return productRepository.findAll(byPriceLess(price));
    }

    @Override
    public Product updateProduct(Product product) {
        return null;
    }

    @Override
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }
}
