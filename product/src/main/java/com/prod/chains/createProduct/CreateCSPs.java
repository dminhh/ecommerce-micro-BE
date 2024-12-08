package com.prod.chains.createProduct;

import com.prod.chains.Chain;
import com.prod.chains.ChainHandler;
import com.prod.chains.DTO.ChainDataDTO;
import com.prod.facades.DTO.ColorSizeQuantityDTO;
import com.prod.facades.DTO.ProductDTO;
import com.prod.models.carts.Color;
import com.prod.models.carts.Color_Size_Product;
import com.prod.models.carts.Size;
import com.prod.models.carts.Small_Quantity;
import com.prod.models.details.Detail;
import com.prod.models.details.Quantity;
import com.prod.services.carts.IColorService;
import com.prod.services.carts.IColorSizeProductService;
import com.prod.services.carts.ISizeService;
import com.prod.services.carts.ISmallQuantityService;
import com.prod.services.details.IDetailService;
import com.prod.services.details.IQuantityService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
@Builder
public class CreateCSPs implements ChainHandler<ProductDTO> {
    private final IColorService colorService;
    private final ISizeService sizeService;
    private final ISmallQuantityService smallQuantityService;
    private final IColorSizeProductService colorSizeProductService;
    private final IDetailService detailService;
    private final IQuantityService quantityService;

    @Override
    public Chain<ProductDTO> handle(ChainDataDTO<ProductDTO> chainDataDTO) {
        if (chainDataDTO.isSuccess()) {
            ProductDTO productDTO3 = chainDataDTO.getValue();
            List<ColorSizeQuantityDTO> colorSizeQuantityDTOS= new ArrayList<>();

            for (ColorSizeQuantityDTO csquanDTO : chainDataDTO.getValue().getCsq()) {
                Color color = createColorIfDoesntExist(csquanDTO.getCode(), csquanDTO.getColor());
                Size size = createSizeIfDoesntExist(csquanDTO.getSize());
                Color_Size_Product csp = colorSizeProductService.createColorSizeProduct(
                        Color_Size_Product.builder()
                                .size_id(size.getId())
                                .color_id(color.getId())
                                .product_id(chainDataDTO.getValue().getProductId())
                                .build()
                );
                Small_Quantity s_quantity = createSmallQuantityIfDoesntExist(
                        csquanDTO.getQuantity(),
                        csp.getId(),
                        csp.getProduct_id());
                int stock;
                if (s_quantity.getQuantity() == 0) {
                    stock=0;
                }
                else{
                    stock = Math.abs(s_quantity.getQuantity()-s_quantity.getSold());
                }
                colorSizeQuantityDTOS.add(
                        ColorSizeQuantityDTO.builder()
                                .color(color.getValue())
                                .color_id(color.getId())
                                .size(size.getValue())
                                .size_id(size.getId())
                                .sold(s_quantity.getSold())
                                .stock(stock)
                                .build()
                );
            }
            productDTO3.setCsq(colorSizeQuantityDTOS);
            chainDataDTO.setValue(productDTO3).setSuccess(true);
        }
        return new Chain<>(this);
    }

    private Small_Quantity createSmallQuantityIfDoesntExist(int value,
                                                            int id,
                                                            int productId) {
        Optional<Small_Quantity> smallQuantity = smallQuantityService.getByCSProductId(id);
        if (smallQuantity.isEmpty()) {
            //khong the null, vi da tao truoc do
            Detail detail = detailService.getDetailByProductId(productId).get();
            Quantity quantity = quantityService.getQuantityById(detail.getQuantity_id()).get();
            return smallQuantityService.create(
                    Small_Quantity.builder()
                            .quantity_id(quantity.getId())
                            .quantity(value)
                            .color_size_product_id(id)
                            .build()
            );
        } else {
            int exist = smallQuantity.get().getQuantity();
            Small_Quantity smallQuantity1 = smallQuantity.get();
            smallQuantity1.setUpdate_at(LocalDateTime.now());
            smallQuantity1.setQuantity(value);
            smallQuantity1.setSold(Math.abs(exist - value));
            return smallQuantityService.create(smallQuantity1);
        }
    }


    private Color createColorIfDoesntExist(String code, String value) {
        Optional<Color> _color = colorService.getColorByCode(
                code
        );
        return _color.orElseGet(() -> colorService.createColor(
                Color.builder()
                        .code(code)
                        .value(value)
                        .build()
        ));
    }

    private Size createSizeIfDoesntExist(String value) {
        Optional<Size> _size = sizeService.getSizeByValue(value);
        return _size.orElseGet(() -> sizeService.createSize(
                Size.builder()
                        .value(value)
                        .build()
        ));
    }
}
