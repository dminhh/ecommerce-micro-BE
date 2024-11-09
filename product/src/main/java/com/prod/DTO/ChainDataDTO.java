package com.prod.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ChainDataDTO<T> {
    private T value;
    private String message;
    private String userEmail;
    private boolean success;

    public ChainDataDTO<T> setMessage(String message) {
        this.message = message;
        return this;
    }
}
