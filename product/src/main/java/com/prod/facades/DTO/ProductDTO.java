package com.prod.facades.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDTO {
    private int productId;
    private String title;
    private long price;
    private String label;
    private int category;
    private int season_id;
    private List<ImageDTO> images;
    private List<ColorSizeQuantityDTO> csq;
}
