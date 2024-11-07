package com.prod.facades;

import com.common.DTO.ResponseObject;
import com.prod.facades.DTO.LabelDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.models.products.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface IProductFacade {
    //create
    ResponseObject<ProductDTO> createProduct(ProductDTO product);
    //update
    ResponseObject<ProductDTO> updateProduct(ProductDTO productDTO);
    //read
    ResponseObject<List<ProductDTO>> getProducts();
    ResponseObject<List<ProductDTO>> getProductsByLabelId(int id);
    ResponseObject<List<ProductDTO>> getProductsByCategoryId(int id);
}
