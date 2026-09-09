package com.mapstruct.SimpleApi.finazon.service;

import com.mapstruct.SimpleApi.finazon.models.AlphaVantageExternalRequest;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlphaVantageService {

    @Autowired
    KafkaClientCallHelper kafkaClientCallHelper;

    public ApiResponse fetchStockData(AlphaVantageExternalRequest externalStockRequest) throws Exception {
        ApiResponse apiResponse;

        apiResponse = kafkaClientCallHelper.fetchStockInformation(externalStockRequest);

        return apiResponse;
    }
}
