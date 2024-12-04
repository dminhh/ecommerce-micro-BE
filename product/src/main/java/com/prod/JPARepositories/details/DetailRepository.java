package com.prod.JPARepositories.details;

import com.prod.models.details.Detail;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@EnableJpaRepositories
public interface DetailRepository extends JpaRepository<Detail, Integer>,
        JpaSpecificationExecutor<Detail> {

    interface Specs {
        static Specification<Detail> byProductId(int product_id) {
            return (root, query, cb) -> cb.equal(root.get("product_id"), product_id);
        }

        static Specification<Detail> byCategoryId(int category_id) {
            return (root, query, cb) -> cb.equal(root.get("category_id"), category_id);
        }

        static Specification<Detail> bySeasonId(int season_id) {
            return (root, query, cb) -> cb.equal(root.get("season_id"), season_id);
        }

        static Specification<Detail> byQuantityId(int quantity_id) {
            return (root, query, cb) -> cb.equal(root.get("quantity_id"), quantity_id);
        }

        static Specification<Detail> byCode(String code) {
            return (root, query, cb) -> cb.equal(root.get("code"), code);
        }
    }
}
