package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.models.products.Overview;
import org.springframework.stereotype.Service;

@Service
public interface IOverviewFacade {
    ResponseObject<Overview> createOverview(Overview overview);
}
