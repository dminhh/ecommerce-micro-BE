package com.prod.facades.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CSPCartDTO {
    private int cart_product_id;
    private int quantity;
    private int csp_id;
    private int cart_id;
    private int product_id;
    private String name;
    private long price;
    private int order_id;
    private int small_quantity_id;
}
