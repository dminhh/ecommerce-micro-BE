package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.models.details.Detail;
import org.springframework.stereotype.Service;


@Service
public interface IDetailFacade {
    ResponseObject<Detail> getDetailByProductId(int id);
}
