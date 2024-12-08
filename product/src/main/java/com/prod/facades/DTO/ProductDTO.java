package com.prod.facades.DTO;

import jakarta.persistence.Column;
import jakarta.persistence.Lob;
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
    @Builder.Default
    private double score = 0.0;
    private int stock;
    private int sold;
    private String description;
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
