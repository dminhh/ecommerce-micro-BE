package com.prod.facades.impl;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.SaleDTO;
import com.prod.facades.ISaleFacade;
import com.prod.models.products.Sale;
import com.prod.models.products.Sale_Product;
import com.prod.services.products.ISaleProductService;
import com.prod.services.products.ISaleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class SaleFacade implements ISaleFacade {
    @Autowired
    private ISaleService saleService;
    @Autowired
    private ISaleProductService saleProductService;
    @Override
    public ResponseObject<Sale> createSale(SaleDTO saleDTO) {
        Sale sale = Sale.builder()
                .season_id(saleDTO.getSeason_id())
                .value(saleDTO.getValue())
                .start(saleDTO.getStart())
                .end(saleDTO.getEnd())
                .build();
        Sale newSale = saleService.createSale(sale);
        Sale_Product saleProduct = Sale_Product.builder()
                .saleId(newSale.getId())
                .build();
        saleProductService.createSaleProduct(saleProduct);
        return ResponseObject.<Sale>builder()
                .data(newSale)
                .message("Da tao sale")
                .isSuccess(true)
                .build();
    }

    @Override
    public ResponseObject<Sale> createSaleProduct(SaleDTO saleDTO) {
        return null;
    }

    @Override
    public ResponseObject<Sale> getSaleById(SaleDTO saleDTO) {
        return null;
    }

    @Override
    public ResponseObject<List<Sale>> getAllSalesBySeasonId(SaleDTO saleDTO) {
        return null;
    }

    @Override
    public ResponseObject<List<Sale>> getAllSalesBeforeDate(SaleDTO saleDTO) {
        return null;
    }

    @Override
    public ResponseObject<List<Sale>> getAllSalesAfterDate(SaleDTO saleDTO) {
        return null;
    }

    @Override
    public ResponseObject<List<Sale>> getAllSalesBetweenDate(SaleDTO saleDTO) {
        return null;
    }

    @Override
    public ResponseObject<List<Sale>> getAllSalesByNow() {
        return null;
    }

    @Override
    public ResponseObject<Sale> deleteSaleById(SaleDTO saleDTO) {
        return null;
    }
    private String getListProduct(SaleDTO saleDTO) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < saleDTO.getProduct_ids().size() - 1; i++) {
            stringBuilder.append(saleDTO.getProduct_ids().get(i)).append(",");
        }
        stringBuilder.append(saleDTO.getProduct_ids().get(saleDTO.getProduct_ids().size() - 1));
        return stringBuilder.toString();
    }
    private List<Integer> getStringProduct(String product_id) {
        List<Integer> productIds = new ArrayList<>();
        Arrays.stream(product_id.split(",")).toList().forEach(
                str -> productIds.add(Integer.parseInt(str))
        );
        return productIds;
    }
}
