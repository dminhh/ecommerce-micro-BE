package com.infor.DTO;

import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@Component
public class AddressDTO {
    private int city_id;
    private int district_id;
    private int ward_id;
    private String street;
    private int user_id;
    @Nullable
    private String phone = "";
}
