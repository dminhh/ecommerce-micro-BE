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
    @JsonProperty("product_id")
    private int product_id;
    @JsonProperty("cart_product_id")
    private int cart_product_id;
    private int price;
}
