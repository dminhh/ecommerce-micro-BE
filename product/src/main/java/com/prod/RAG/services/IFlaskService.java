package com.prod.RAG.services;

import com.prod.RAG.model.RagDTO;
import org.springframework.stereotype.Service;

@Service
public interface IFlaskService {
    RagDTO getAnswerFromFlask(String question);
}
