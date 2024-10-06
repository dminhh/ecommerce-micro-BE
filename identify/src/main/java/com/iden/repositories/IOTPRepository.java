package com.iden.repositories;

import com.iden.models.OTP;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.stereotype.Repository;


@Repository
@EnableJpaRepositories
public interface IOTPRepository extends JpaRepository<OTP, Integer>, JpaSpecificationExecutor<OTP> {
    interface Specs{
        static Specification<OTP> byAccountId(int accountid){
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.equal(root.get("accountid"), accountid);
        }
        static Specification<OTP> byOTPCode(String otp){
            return (root, query, criteriaBuilder)
                    -> criteriaBuilder.equal(root.get("otp"), otp);
        }

    }
}
