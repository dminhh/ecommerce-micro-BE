package com.prod.facades.DTO;

import com.prod.validators.ProductInOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderDTO {
    private int id;
    private int user_id;
    @ProductInOrder
    private List<OrderProductDTO> products;
    private int total;
    private int address_id;
    private String user_email;
}
