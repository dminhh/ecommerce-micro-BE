package com.prod.services.elk.impl;

import com.prod.JPARepositories.elk.ElkProductRepository;
import com.prod.models.elk.ElkProducts;
import com.prod.services.elk.IElkProductService;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ElkProductService implements IElkProductService {
    private static final Logger log = LoggerFactory.getLogger(ElkProductService.class);
    private final ElkProductRepository elkProductRepository;

    @Override
    public Page<ElkProducts> getSortedProducts(int page, int size) {
        // Tạo đối tượng Pageable với số trang và kích thước trang
        Pageable pageable = PageRequest.of(page, size);
        return elkProductRepository.findAllByOrderByScoreDescUpdateAtDesc(pageable);
    }
    @Override
    public ElkProducts createProduct(ElkProducts product) {
        if (elkProductRepository.existsByDbId(product.getDbId())) {
            return null;
        }

        // Nếu sản phẩm chưa tồn tại, thì lưu vào Elasticsearch
        return elkProductRepository.save(product);
    }
    @Override
    public boolean createListProduct(List<ElkProducts> products) {
        try {
            elkProductRepository.saveAll(products);
            return true;
        }catch (Exception e) {
            return false;
        }
    }

    @Override
    public ElkProducts updateProduct(String dbId, ElkProducts updatedProduct) {

        try {
            Optional<ElkProducts> existingProductOptional = elkProductRepository.findByDbId(dbId);

            if (existingProductOptional.isPresent()) {
                ElkProducts existingProduct = existingProductOptional.get();

                // Cập nhật các trường cần thiết từ updatedProduct
                existingProduct.setTitle(updatedProduct.getTitle());
                existingProduct.setPrice(updatedProduct.getPrice());
                existingProduct.setDiscount(updatedProduct.getDiscount());
                existingProduct.setRating(updatedProduct.getRating());
                existingProduct.setSold(updatedProduct.getSold());
                existingProduct.setImages(updatedProduct.getImages());
                existingProduct.setDbId(updatedProduct.getDbId());  // Cập nhật dbId nếu cần

                // Lưu lại sản phẩm đã cập nhật vào Elasticsearch
                return elkProductRepository.save(existingProduct);
            } else {
                return null;
            }
        }catch (Exception e){
            log.error(e.getMessage());
            return null;
        }
    }

    @Override
    public ElkProducts findProductByDbId(String dbId) {
        try {
            Optional<ElkProducts> existingProductOptional = elkProductRepository.findByDbId(dbId);

            return existingProductOptional.orElse(null);
        }catch (Exception e){
            log.error(e.getMessage());
            return null;
        }
    }

    @Override
    public ElkProducts updateScore(String dbId, double scoreChange) {
        try {
            Optional<ElkProducts> existingProductOptional = elkProductRepository.findByDbId(dbId);

            if (existingProductOptional.isPresent()) {
                ElkProducts existingProduct = existingProductOptional.get();

                // Cập nhật điểm sản phẩm
                double newScore = existingProduct.getScore() + scoreChange;
                existingProduct.setScore(newScore);

                // Lưu lại sản phẩm đã cập nhật score vào Elasticsearch
                return elkProductRepository.save(existingProduct);
            } else {
                return null;
            }
        }catch (Exception e){
            log.error(e.getMessage());
            return null;
        }
    }
}
