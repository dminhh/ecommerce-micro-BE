package com.prod.facades.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BillDTO {
    private int id;
    private String phone;
    private String address;
    private String user;
    private String bill_status;
    private int order_id;
    private List<OrderProductDTO> products;
    private long total;
    private String order_status;
    private LocalDateTime dateTime;
}
