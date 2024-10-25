package com.prod.repositories;

import com.prod.models.Cart_Size_Product;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
@EnableJpaRepositories
public interface CartSizeProductRepository extends JpaRepository<Cart_Size_Product, Integer>,
        JpaSpecificationExecutor<Cart_Size_Product> {
    interface Specs {
        static Specification<Cart_Size_Product> byProductId(int productId) {
            return (root, query, cb) -> cb.equal(root.get("product_id"), productId);
        }
        static Specification<Cart_Size_Product> bySizeProductId(int sizeProductId) {
            return (root, query, cb) -> cb.equal(root.get("size_product_id"), sizeProductId);
        }
    }
}
