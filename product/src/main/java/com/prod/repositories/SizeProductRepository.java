package com.prod.repositories;

import com.prod.models.Size_Product;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface SizeProductRepository extends JpaRepository<Size_Product, Integer>,
        JpaSpecificationExecutor<Size_Product> {
    interface Specs {
        static Specification<Size_Product> bySizeId(int size_id) {
            return (root, query, cb) -> cb.equal(root.get("size_id"), size_id);
        }
        static Specification<Size_Product> byProductId(int product_id) {
            return (root, query, cb) -> cb.equal(root.get("product_id"), product_id);
        }
        static Specification<Size_Product> bySizeIdAndProductId(int sId, int pId) {
            return Specification.where(bySizeId(sId)).and(byProductId(pId));
        }
    }
}
