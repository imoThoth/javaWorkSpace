package com.mapstruct.SimpleApi.finazon.messaging;

import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Qualifier("rawStockProducer")
public class RawStockProducerProducer implements MessageProducerContract {

    private static final String TOPIC = "rawStockResponse";

    private KafkaTemplate<String, String> kafkaTemplate;

    public RawStockProducerProducer(KafkaTemplate<String, String> kafkaTemplate){
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void message(String topic, String message) {
        kafkaTemplate.send(TOPIC, message);
    }

    public void sendRawStockMessage(ApiResponse response){
       message(TOPIC, response.toString());
    }


}
