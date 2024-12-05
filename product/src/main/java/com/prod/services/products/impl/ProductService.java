package com.prod.services.products.impl;

import com.prod.JPARepositories.products.ProductRepository;
import com.prod.models.products.Product;
import com.prod.services.ServicePage;
import com.prod.services.products.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static com.prod.JPARepositories.products.ProductRepository.Specs.*;

@Service
public class ProductService extends ServicePage<Product> implements IProductService {
    @Autowired
    private ProductRepository repository;

    @Override
    public Product createProduct(Product product) {
        if (product.getCreate_at() != product.getUpdate_at()) {
            product.setUpdate_at(LocalDateTime.now());
        }
        return repository.save(product);
    }

    @Override
    public List<Product> createProducts(List<Product> products) {
        return repository.saveAll(products);
    }

    @Override
    public Optional<Product> getProductById(int id) {
        return repository.findById(id);
    }

    @Override
    public List<Product> getProductsByTitle(String title) {
        return repository.findAll(byTitle(title));
    }

    @Override
    public List<Product> getProducts() {
        return repository.findAll();
    }

    @Override
    public Page<Product> getProductsByPage(int page, int size, String sortField, String sortDirect) {
        Pageable pageable = PageRequest.of(page - 1, size, getSortDirect(sortDirect), sortDirect);
        return repository.findAll(pageable);
    }


    @Override
    public List<Product> getProductsByScore(double score) {
        return repository.findAll(byScore(score));
    }

    @Override
    public List<Product> getProductsByScoreAndTitle(String name, double score) {
        return repository.findAll(byScoreAndByTitle(name, score));
    }

    @Override
    public List<Product> getProductsByPriceRange(long lower, long upper) {
        return repository.findAll(byPriceInRange(lower, upper));
    }

    @Override
    public List<Product> getProductsByPriceRangeAndTitle(String name, long lower, long upper) {
        return repository.findAll(byPriceInRangeAndByTitle(lower, upper, name));
    }

    @Override
    public List<Product> getProductsByPriceGreaterThan(long price) {
        return repository.findAll(byPriceGreater(price));
    }

    @Override
    public List<Product> getProductsByPriceLessThan(long price) {
        return repository.findAll(byPriceLess(price));
    }

    @Override
    public Product updateProduct(Product product) {
        return null;
    }

    @Override
    public void deleteProduct(int id) {
        repository.deleteById(id);
    }
}
