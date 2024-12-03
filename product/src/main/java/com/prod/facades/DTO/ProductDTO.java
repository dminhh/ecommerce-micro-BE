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
    //product
    private int productId;
    private String title;
    private long price;
    private double score;
    //label
    private List<String> label;
    //category
    private int category;
    //season
    private int season_id;
    //image
    private List<ImageDTO> images;
    //color size quantity
    private List<ColorSizeQuantityDTO> csq;
}
