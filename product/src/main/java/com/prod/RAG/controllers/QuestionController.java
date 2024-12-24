package com.prod.RAG.controllers;

import com.common.DTO.ResponseObject;
import com.prod.RAG.model.RagDTO;
import com.prod.RAG.services.IFlaskService;
import com.prod.facades.DTO.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ques")
public class QuestionController {
    @Autowired
    private IFlaskService flaskService;

    @GetMapping("/ask")
    public ResponseEntity<ResponseObject<List<ProductDTO>>> handleQuestion(@RequestParam String question) {
        if (question == null || question.isEmpty()) {
            return ResponseEntity.badRequest().body(
                    ResponseObject.<List<ProductDTO>>builder()
                            .message("Câu hỏi không được để trống.")
                            .build()
            );
        }

        // Gửi câu hỏi tới Flask
        RagDTO answer = flaskService.getAnswerFromFlask(question);
        if (answer.getProducts() == null) {
            return ResponseEntity.badRequest().body(
                    ResponseObject.<List<ProductDTO>>builder()
                            .message("Không tìm thấy sản phẩm phù hợp")
                            .build()
            );
        } else {
            return ResponseEntity.ok().body(
                    ResponseObject.<List<ProductDTO>>builder()
                            .data(answer.getProducts())
                            .message(answer.getAnswer())
                            .isSuccess(true)
                            .build()
            );
        }
    }
}
