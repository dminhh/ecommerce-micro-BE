package com.prod.facades.impl;

import com.common.DTO.ResponseObject;
import com.prod.chains.Chain;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.chains.createProduct.*;
import com.prod.facades.DTO.ProductDTO;
import com.prod.facades.IProductFacade;
import com.prod.models.products.*;
import com.prod.services.details.*;
import com.prod.services.products.*;
import com.prod.services.carts.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ProductFacade implements IProductFacade {
    @Autowired
    private ILabelService labelService;
    @Autowired
    private IProductService productService;
    @Autowired
    private ILabelProductService labelProductService;
    @Autowired
    private ISaleProductService saleProductService;
    @Autowired
    private ISaleService saleService;
    @Autowired
    private IImageService imageService;
    @Autowired
    private IOverviewService overviewService;
    @Autowired
    private IReviewService reviewService;
    @Autowired
    private ISeasonService seasonService;
    @Autowired
    private ICategoryService categoryService;
    @Autowired
    private IColorService colorService;
    @Autowired
    private ISizeService sizeService;
    @Autowired
    private ISmallQuantityService smallQuantityService;
    @Autowired
    private IColorSizeProductService cspService;
    @Autowired
    private IDetailService detailService;

    @Override
    public ResponseObject<ProductDTO> createProduct(ProductDTO product) {
        try {
            ChainDataDTO<ProductDTO> dataDTO = ChainDataDTO.<ProductDTO>builder()
                    .value(product)
                    .build();
            Chain<ProductDTO> chain = new Chain<ProductDTO>()
                    .add(new GetSeasonById(seasonService))
                    .add(new GetCategoryById(categoryService))
                    .add(CreateProduct.builder()
                            .productService(productService)
                            .detailService(detailService)
                            .build())
                    .add(GetLabelByName.builder()
                            .labelService(labelService)
                            .labelProductService(labelProductService)
                            .build())
                    .add(new CreateImages(imageService))
                    .add(CreateCSPs.builder()
                            .colorService(colorService)
                            .sizeService(sizeService)
                            .smallQuantityService(smallQuantityService)
                            .colorSizeProductService(cspService)
                            .build());
            chain.execute(dataDTO);
            if (dataDTO.isSuccess()) {
                return ResponseObject.<ProductDTO>builder()
                        .data(product)
                        .isSuccess(true)
                        .message("Tao san pham thanh cong")
                        .build();
            } else return ResponseObject.<ProductDTO>builder()
                    .message("Khong the tao moi san pham")
                    .build();
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseObject.<ProductDTO>builder()
                    .message("Gap loi server")
                    .build();
        }
    }

    @Override
    public ResponseObject<ProductDTO> updateProduct(ProductDTO productDTO) {
        try {
            ChainDataDTO<ProductDTO> dataDTO = ChainDataDTO.<ProductDTO>builder()
                    .value(productDTO)
                    .build();
            Chain<ProductDTO> chain = new Chain<ProductDTO>()
                    .add(new GetSeasonById(seasonService))
                    .add(new GetCategoryById(categoryService))
                    .add(UpdateProduct.builder()
                            .productService(productService)
                            .detailService(detailService)
                            .build())
                    .add(GetLabelByName.builder()
                            .labelService(labelService)
                            .labelProductService(labelProductService)
                            .build())
                    .add(new CreateImages(imageService))
                    .add(CreateCSPs.builder()
                            .colorService(colorService)
                            .sizeService(sizeService)
                            .smallQuantityService(smallQuantityService)
                            .colorSizeProductService(cspService)
                            .build());
            chain.execute(dataDTO);
            if (dataDTO.isSuccess()) {
                return ResponseObject.<ProductDTO>builder()
                        .data(productDTO)
                        .isSuccess(true)
                        .message("Tao san pham thanh cong")
                        .build();
            } else return ResponseObject.<ProductDTO>builder()
                    .message("Khong the tao moi san pham")
                    .build();
        } catch (Exception e) {
            log.error(e.getMessage());
            return ResponseObject.<ProductDTO>builder()
                    .message("Gap loi server")
                    .build();
        }
    }

    @Override
    public ResponseObject<List<ProductDTO>> getProducts() {
//        try {
//            return ResponseObject.<List<ProductDTO>>builder()
//
//                    .build()
//        }
        return null;
    }

    @Override
    public ResponseObject<List<ProductDTO>> getProductsByLabelId(int id) {
        return null;
    }

    @Override
    public ResponseObject<List<ProductDTO>> getProductsByCategoryId(int id) {
        return null;
    }

}
