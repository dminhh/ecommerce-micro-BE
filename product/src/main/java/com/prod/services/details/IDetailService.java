package com.prod.services.details;

import com.prod.models.details.Detail;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface IDetailService {
    //create
    Detail createDetail(Detail detail);
    //get
    Optional<Detail> getDetailById(int id);
    Optional<Detail> getDetailByProductId(int productId);
    List<Detail> getDetailsByCategoryId(int categoryId);
    List<Detail> getDetailsBySeasonId(int seasonId);
    //delete
    void deleteDetailById(int id);
    void deleteDetail(Detail detail);
}
