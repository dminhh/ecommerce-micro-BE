package com.prod.repositories;

import com.prod.models.Overview;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@EnableJpaRepositories
@Repository
public interface OverviewRepository extends JpaRepository<Overview, Integer>,
        JpaSpecificationExecutor<Overview> {
    interface Specs {
        /**
         * Hàm truy xuất overview theo product id
         * */
        static Specification<Overview> byProductId(int productId) {
            return (root, query, cb)
                    -> cb.equal(root.get("product_id"), productId);
        }
    }
}
