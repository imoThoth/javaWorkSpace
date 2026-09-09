package com.mapstruct.SimpleApi.finazon.messaging;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaMetaDataStockConsumer implements MessageConsumerContract{

    @KafkaListener(topics = "metaDataResponse", groupId = "stock-info-group")
    public void consume(String apiResponse){
        System.out.println("Refined Message: " + apiResponse);
    }
}
