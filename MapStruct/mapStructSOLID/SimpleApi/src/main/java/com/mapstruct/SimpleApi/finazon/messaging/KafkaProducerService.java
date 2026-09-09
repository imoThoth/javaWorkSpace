//package com.mapstruct.SimpleApi.finazon.messaging;
//
//import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
//import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.MetaData;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.stereotype.Service;
//
//@Service
//public class KafkaProducerService {
//
//    private static final String TOPIC = "rawStockResponse";
//    private static final String METADATA_TOPIC = "metaDataResponse";
//
//    private KafkaTemplate<String, String> kafkaTemplate;
//
//    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
//        this.kafkaTemplate = kafkaTemplate;
//    }
//
//    public void sendMessage(ApiResponse apiResponse) {
//        kafkaTemplate.send(TOPIC, apiResponse.toString());
//    }
//
//    public void sendMetaData(MetaData apiResponse){
//        kafkaTemplate.send(METADATA_TOPIC, apiResponse.toString());
//    }
//}
