package com.prod.JPARepositories.products;

import com.prod.models.products.Label;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
@EnableJpaRepositories
public interface LabelProductRepository extends JpaRepository<Label, Integer>,
        JpaSpecificationExecutor<Label> {
    interface Specs{
        static Specification<Label> byProductId(int productId){
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.equal(root.get("product_id"), productId);
        }
        static Specification<Label> byLabelId(int labelId){
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.equal(root.get("label_id"), labelId);
        }
    }
}
