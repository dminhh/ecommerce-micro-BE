package com.prod.kafka.producers;

import com.common.utils.ConvertJson;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderProducer {
    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;
    @Autowired
    private ConvertJson convertJson;

    public void send(String key, Object obj) {
        try {
            String type = obj.getClass().getSimpleName().toLowerCase();
            String value = convertJson.convertToJson(obj);
            switch (type){
                case "order" -> {
                    kafkaTemplate.send(type + "-topic", key, value);
                }
                default -> {
                    log.error("Topic {} khong hop le", type);
                }
            }
        } catch (Exception e){
            log.error(e.getMessage());
        }
    }
}
