package com.prod.services.elk;

import com.prod.models.elk.ElkProducts;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IElkProductService {
    Page<ElkProducts> getSortedProducts(int page, int size);
    ElkProducts createProduct(ElkProducts product);
    ElkProducts updateProduct(String dbId, ElkProducts product);
    ElkProducts findProductByDbId(String id);
    ElkProducts updateScore(String dbId, double scoreChange);
    boolean createListProduct(List<ElkProducts> product);
}
