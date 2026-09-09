//package com.mapstruct.SimpleApi.finazon.config;
//
//import com.mapstruct.SimpleApi.finazon.messaging.StockInfoSubscriber;
//import com.mapstruct.SimpleApi.finazon.service.ApiClientCallHelper;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class SubscribersConfig {
//
//    @Bean
//    public StockInfoSubscriber stockInfoSubscriber(ApiClientCallHelper alphaVantageService) {
//        StockInfoSubscriber subscriber = new StockInfoSubscriber();
//        alphaVantageService.registerSubscriber(subscriber);
//        return subscriber;
//    }
//}
