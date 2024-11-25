package com.prod.batch.DTO;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table
public class ProductData {
    @Id
    private int id;
    private String title;
    private String description;
    private Double star;
    private int price;
    private String categoryCode;
    private String priceCode;
    private String images;
    private int quantity;
    private Double sale;
    private int quantitySold;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
