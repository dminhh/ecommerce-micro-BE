package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.OverviewDTO;
import com.prod.models.products.Overview;
import org.hibernate.sql.ast.tree.expression.Over;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IOverviewFacade {
    ResponseObject<Overview> createOverview(OverviewDTO overview);
    ResponseObject<Overview> getOverview(OverviewDTO overview);
    ResponseObject<List<Overview>> getAllOverviewsByProductId(OverviewDTO overviewDTO);
    ResponseObject<List<Overview>> getAllOverviewsByUserId(OverviewDTO overviewDTO);
}
