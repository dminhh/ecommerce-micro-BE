package com.prod.facades.DTO;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderProductDTO {
    //cart
    @JsonProperty("cart_product_id")
    private int cart_product_id;
    //product
    @JsonProperty("product_id")
    private int product_id;
    @JsonProperty("name")
    private String name;
    @JsonProperty("image")
    private String image;
    @JsonProperty("quantity")
    private int quantity;
    @JsonProperty("price")
    private long price;
    @JsonProperty("color")
    private String color;
    @JsonProperty("size")
    private String size;
}
