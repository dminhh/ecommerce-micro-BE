package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.SaleDTO;
import com.prod.models.products.Sale;
import com.prod.models.products.Sale_Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ISaleFacade {
    ResponseObject<Sale> createSale(SaleDTO saleDTO);
    ResponseObject<Sale> createSaleProduct(SaleDTO saleDTO);
    ResponseObject<Sale> getSaleById(SaleDTO saleDTO);
    ResponseObject<List<Sale>> getAllSalesBySeasonId(SaleDTO saleDTO);
    ResponseObject<List<Sale>> getAllSalesBeforeDate(SaleDTO saleDTO);
    ResponseObject<List<Sale>> getAllSalesAfterDate(SaleDTO saleDTO);
    ResponseObject<List<Sale>> getAllSalesBetweenDate(SaleDTO saleDTO);
    ResponseObject<List<Sale>> getAllSalesByNow();
    ResponseObject<Sale> deleteSaleById(SaleDTO saleDTO);
}
