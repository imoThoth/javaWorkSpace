package com.mapstruct.SimpleApi.finazon.messaging;

import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.MetaData;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Qualifier("metaDataProducer")
public class MetaDataProducerProducer implements MessageProducerContract {

    private static final String METADATA_TOPIC = "metaDataResponse";

    private KafkaTemplate<String, String> kafkaTemplate;

    public MetaDataProducerProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void message(String topic, String message) {
        kafkaTemplate.send(METADATA_TOPIC , message);
    }

    public void sendMetaData(MetaData apiResponse){
        message(METADATA_TOPIC, apiResponse.toString());
    }
}
