//package com.mapstruct.SimpleApi.service;
//
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.mapstruct.SimpleApi.finazon.mapper.TimeSeriesMapper;
//import com.mapstruct.SimpleApi.finazon.models.AlphaVantageExternalRequest;
//import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
//import com.mapstruct.SimpleApi.finazon.service.AlphaVantageService;
//import com.mapstruct.SimpleApi.finazon.service.ApiClientCallHelper;
//import com.mapstruct.SimpleApi.finazon.service.KafkaClientCallHelper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.util.Map;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.anyString;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//@SpringBootTest
//public class AlphaVantageServiceTest {
//
//    @InjectMocks
//    private AlphaVantageService alphaVantageService;
//
//    @Mock
//    private ApiClientCallHelper apiClientCall;
//
//    @Mock
//    private KafkaClientCallHelper kafkaClientCallHelper;
//
//    private AlphaVantageExternalRequest request;
//    private ApiResponse apiResponseMock;
//
//    @BeforeEach
//    public void setup() throws Exception {
//        request = new AlphaVantageExternalRequest();
//        request.setStockQuery("IBM");
//
//        String jsonResponse = "{\"Meta Data\": {\"1. Information\": \"Daily Prices (open, high, low, close) and Volumes\", \"2. Symbol\": \"AAPL\", \"3. Last Refreshed\": \"2024-08-01\", \"4. Output Size\": \"Compact\", \"5. Time Zone\": \"US/Eastern\"}, \"Time Series (Daily)\": {\"2024-08-01\": {\"1. open\": \"224.3700\", \"2. high\": \"224.4800\", \"3. low\": \"223.1200\", \"4. close\": \"224.0700\", \"5. volume\": \"1200000\"}}}";
//        ObjectMapper objectMapper = new ObjectMapper();
//        Map<String, Object> responseMap = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {});
//        apiResponseMock = TimeSeriesMapper.INSTANCE.toApiResponse(responseMap);
//
//        when(apiClientCall.getApiResponse(anyString())).thenReturn(apiResponseMock);
//        when(kafkaClientCallHelper.fetchStockInformation(any())).thenReturn(apiResponseMock);
//    }
//
//    @Test
//    void testFetchStockInformation() throws Exception {
//
//        ApiResponse apiResponse = alphaVantageService.fetchStockData(request);
//        assertEquals(apiResponseMock, apiResponse);
//    }
//}
