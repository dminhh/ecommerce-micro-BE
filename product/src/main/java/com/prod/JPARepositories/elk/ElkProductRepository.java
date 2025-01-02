package com.prod.JPARepositories.elk;

import com.prod.models.elk.ElkProducts;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.Optional;

public interface ElkProductRepository extends ElasticsearchRepository<ElkProducts, String> {
    Optional<ElkProducts> findByDbId(String dbId);
    boolean existsByDbId(String dbId);
    Page<ElkProducts> findAllByOrderByScoreDescUpdateAtDesc(Pageable pageable);
}
