package com.infor.repositories;

import com.infor.models.User;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;

@Repository
@EnableJpaRepositories
public interface UserRepository extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User> {
    interface Specs {
        static Specification<User> byPhone(String phone) {
            return (root, query, cb) -> cb.equal(root.get("phone"), phone);
        }
        static Specification<User> byFullName(String full_name) {
            return (root, query, cb) -> cb.equal(root.get("full_name"), full_name);
        }
        static Specification<User> byAccountId(int account_id) {
            return (root, query, cb) -> cb.equal(root.get("account_id"), account_id);
        }
    }
}
