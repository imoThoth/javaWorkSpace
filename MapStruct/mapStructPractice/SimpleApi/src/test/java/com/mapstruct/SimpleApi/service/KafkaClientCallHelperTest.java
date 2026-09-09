//package com.mapstruct.SimpleApi.service;
//
//import static org.mockito.Mockito.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//import com.mapstruct.SimpleApi.finazon.models.AlphaVantageExternalRequest;
//import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
//import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.MetaData;
//import com.mapstruct.SimpleApi.finazon.service.HttpResponseParser;
//import com.mapstruct.SimpleApi.finazon.service.JavaCallService;
//import com.mapstruct.SimpleApi.finazon.service.KafkaClientCallHelper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.beans.factory.annotation.Value;
//
//import java.util.HashMap;
//
//public class KafkaClientCallHelperTest {
//
//
//    @Mock
//    private JavaCallService javaCallService;
//
//    @Mock
//    private HttpResponseParser responseParser;
//
//    @InjectMocks
//    private KafkaClientCallHelper kafkaClientCallHelper;
//
//    @Value("${api.alphaVantage.url}")
//    private String alphaVantageURL;
//
//    @BeforeEach
//    public void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    public void testAlphaVantageCall() throws Exception {
//        // Arrange
//        String stockSymbol = "AAPL";
//        String mockUrl = String.format("https://www.alphavantage.co/query?function=TIME_SERIES_DAILY&symbol=%s&apikey=SDYWH6G8OXCUEN8V", stockSymbol);
//        String mockResponse = "{ \"data\": \"some response data\" }";
//
//        ApiResponse mockApiResponse = new ApiResponse(); // Create a mock ApiResponse object
//        mockApiResponse.setMetaData(new MetaData());
//        mockApiResponse.setDailyTimeSeries(new HashMap<>());
//
//        AlphaVantageExternalRequest mockRequest = new AlphaVantageExternalRequest();
//        mockRequest.setStockQuery(stockSymbol);
//
//        when(javaCallService.httpCallHelper(mockUrl)).thenReturn(mockResponse);
//        when(responseParser.alphaVantageResponseParser(mockResponse)).thenReturn(mockApiResponse);
//
//        ApiResponse result = kafkaClientCallHelper.alphaVantageCall(mockRequest);
//
//        assertNotNull(result);
//        assertEquals(mockApiResponse, result);
//        assertEquals(mockApiResponse.getMetaData(), result.getMetaData());
//        assertEquals(mockApiResponse.getDailyTimeSeries(), result.getDailyTimeSeries());
//
//        verify(javaCallService).httpCallHelper(mockUrl);
//        verify(responseParser).alphaVantageResponseParser(mockResponse);
//    }
//
//}
