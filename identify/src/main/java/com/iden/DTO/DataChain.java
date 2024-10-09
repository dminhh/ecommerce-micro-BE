package com.iden.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class DataChain {
    private String email;
    private String OTP;
    private String JWT;
    @Builder.Default
    private boolean isError = false;
    @Builder.Default
    private String error = "";
    @Builder.Default
    private String result = "";
}
