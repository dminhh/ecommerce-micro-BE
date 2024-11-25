package com.prod.facades.impl;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.OverviewDTO;
import com.prod.facades.IOverviewFacade;
import com.prod.models.products.Overview;
import com.prod.services.products.IOverviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OverviewFacade implements IOverviewFacade {
    @Autowired
    private IOverviewService overviewService;

    @Override
    public ResponseObject<Overview> createOverview(OverviewDTO overview) {
        Overview _overview = overviewService.createOverview(
                Overview.builder()
                        .product_id(overview.getProduct_id())
                        .user_id(overview.getUser_id())
                        .build()
        );
        return ResponseObject.<Overview>builder()
                .data(_overview)
                .message("Tao overview thanh cong")
                .isSuccess(true)
                .build();
    }

    @Override
    public ResponseObject<Overview> getOverview(OverviewDTO overview) {
        Optional<Overview> _overview = overviewService.getOverviewById(overview.getId());
        if (_overview.isEmpty())
            return ResponseObject.<Overview>builder()
                .message("Khong tim thay overview")
                .build();
        else return ResponseObject.<Overview>builder()
                .data(_overview.get())
                .message("Tim thay overview")
                .isSuccess(true)
                .build();
    }

    @Override
    public ResponseObject<List<Overview>> getAllOverviewsByProductId(OverviewDTO overviewDTO) {
        List<Overview> overviews = overviewService.getOverviewsByProductId(
                overviewDTO.getProduct_id()
        );
        if (overviews.isEmpty()){
            return ResponseObject.<List<Overview>>builder()
                    .message("Khong tim thay danh sach overview cua san pham")
                    .build();
        } else return ResponseObject.<List<Overview>>builder()
                .data(overviews)
                .message("Da tim thay danh sach overview cua san pham")
                .isSuccess(true)
                .build();
    }

    @Override
    public ResponseObject<List<Overview>> getAllOverviewsByUserId(OverviewDTO overviewDTO) {
        List<Overview> overviews = overviewService.getOverviewsByUserId(
                overviewDTO.getUser_id()
        );
        if (overviews.isEmpty()){
            return ResponseObject.<List<Overview>>builder()
                    .message("Khong tim thay danh sach overview cua nguoi dung")
                    .build();
        } else return ResponseObject.<List<Overview>>builder()
                .data(overviews)
                .message("Da tim thay danh sach overview cua nguoi dung")
                .isSuccess(true)
                .build();
    }
}
