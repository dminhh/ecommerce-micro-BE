package com.prod.chains.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ChainDataDTO<T> {
    private T value;
    private String message;
    private String userEmail;
    @Builder.Default
    private boolean success = true;

    public ChainDataDTO<T> setMessage(String message) {
        this.message = message;
        return this;
    }
    public ChainDataDTO<T> setValue(T value) {
        this.value = value;
        return this;
    }
}
