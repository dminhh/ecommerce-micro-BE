package com.prod.repositories;

import com.prod.models.Product;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

import java.util.PrimitiveIterator;

@Repository
@EnableJpaRepositories
public interface ProductRepository extends JpaRepository<Product, Integer>,
        JpaSpecificationExecutor<Product> {
    interface Specs {
        /**
         * Hàm truy xuất product theo code
         * */
        static Specification<Product> byCode(String code) {
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.equal(root.get("code"), code);
        }
        /**
         * Hàm truy xuất product theo title
         * */
        static Specification<Product> byTitle(String title) {
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.like(root.get("title"), title);
        }
        /**
         * Hàm truy xuất product theo score lớn hơn {}
         * */
        static Specification<Product> byScoreGreater(int min) {
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.greaterThanOrEqualTo(root.get("score"), min);
        }
        /**
         * Hàm truy xuất product theo score nhỏ hơn {}
         * */
        static Specification<Product> byScoreLess(int max) {
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.lessThan(root.get("score"), max);
        }
        /**
         * Hàm truy xuất product theo score trong khoảng
         * */
        static Specification<Product> byScoreInRange(int min, int max) {
            return Specification.where(byScoreGreater(min)).and(byScoreLess(max));
        }
        /**
         * Hàm truy xuất product theo price lớn hơn {}
         * */
        static Specification<Product> byPriceGreater(int min) {
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.greaterThan(root.get("price"), min);
        }
        /**
         * Hàm truy xuất product theo price nhỏ hơn {}
         * */
        static Specification<Product> byPriceLess(int max) {
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.lessThan(root.get("price"), max);
        }
        /**
         * Hàm truy xuất product theo price trong khoảng
         * */
        static Specification<Product> byPriceInRange(int min, int max) {
            return Specification.where(byPriceGreater(min)).and(byPriceLess(max));
        }
        /**
         * Hàm truy xuất product theo season id
         * */
        static Specification<Product> bySeasonId(int season_id) {
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.equal(root.get("season_id"), season_id);
        }
        /**
         * Hàm truy xuất product theo category id
         * */
        static Specification<Product> byCategoryId(int category_id) {
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.equal(root.get("category_id"), category_id);
        }

    }
}
