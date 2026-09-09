//package com.mapstruct.SimpleApi.finazon.messaging;
//
//import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
//import org.springframework.kafka.annotation.KafkaListener;
//import org.springframework.stereotype.Service;
//
//@Service
//public class KafkaConsumerService {
//
//    @KafkaListener(topics = {"rawStockResponse"}, groupId = "stock-info-group")
//    public void consume(String apiResponse) {
//        System.out.println("Consumed message: " + apiResponse);
//    }
//
//    @KafkaListener(topics = "metaDataResponse", groupId = "stock-info-group")
//    public void refined(String apiResponse){
//        System.out.println("Refined Message: " + apiResponse);
//    }
//}
