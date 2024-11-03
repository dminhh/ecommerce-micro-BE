package com.prod.services.products;

import com.prod.models.products.Overview;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface IOverviewService {
    //create
    Overview createOverview(Overview overview);
    //read
    Optional<Overview> getOverviewById(int id);
    List<Overview> getOverviewsByUserId(int userId);
    List<Overview> getOverviewsByProductId(int productId);
    //delete
    void deleteOverviewById(int id);
    void deleteOverview(Overview overview);
}
