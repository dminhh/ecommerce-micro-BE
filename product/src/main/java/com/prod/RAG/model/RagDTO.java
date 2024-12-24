package com.prod.RAG.model;

import com.prod.facades.DTO.ProductDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RagDTO {
    private String answer;
    @Builder.Default
    private List<ProductDTO> products = null;
}
