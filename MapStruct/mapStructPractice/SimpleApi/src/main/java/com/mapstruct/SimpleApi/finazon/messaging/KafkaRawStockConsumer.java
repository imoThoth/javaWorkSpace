package com.mapstruct.SimpleApi.finazon.messaging;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaRawStockConsumer implements MessageConsumerContract{

    @KafkaListener(topics = {"rawStockResponse"}, groupId = "stock-info-group")
    public void consume(String apiResponse) {
        System.out.println("Consumed message: " + apiResponse);
    }
}
