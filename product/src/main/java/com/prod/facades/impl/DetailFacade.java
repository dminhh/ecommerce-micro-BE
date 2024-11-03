package com.prod.facades.impl;

import com.common.DTO.ResponseObject;
import com.common.services.IEmailService;
import com.prod.facades.IDetailFacade;
import com.prod.models.details.Detail;
import com.prod.services.details.ICategoryService;
import com.prod.services.details.IDetailService;
import com.prod.services.details.IQuantityService;
import com.prod.services.details.ISeasonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class DetailFacade implements IDetailFacade {
    private final String ecommerceEmail = "montoan01102002@gmail.com";
    @Autowired
    private IDetailService detailService;
    @Autowired
    private ICategoryService categoryService;
    @Autowired
    private ISeasonService seasonService;
    @Autowired
    private IQuantityService quantityService;
    @Autowired
    private IEmailService emailService;

    @Override
    public ResponseObject<Detail> getDetailByProductId(int id) {
        return null;
    }
}
