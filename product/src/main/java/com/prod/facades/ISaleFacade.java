package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.models.products.Sale;
import com.prod.models.products.Sale_Product;
import org.springframework.stereotype.Service;

@Service
public interface ISaleFacade {
    ResponseObject<Sale> createSale(Sale sale);
    ResponseObject<Sale_Product> createSaleProduct(Sale_Product saleProduct);
}
