//package com.mapstruct.SimpleApi.service;
//
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.mapstruct.SimpleApi.finazon.mapper.TimeSeriesMapper;
//import com.mapstruct.SimpleApi.finazon.messaging.Subscriber;
//import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
//import com.mapstruct.SimpleApi.finazon.service.ApiClientCallHelper;
//import org.apache.http.HttpEntity;
//import org.apache.http.StatusLine;
//import org.apache.http.client.methods.CloseableHttpResponse;
//import org.apache.http.client.methods.HttpGet;
//import org.apache.http.impl.client.CloseableHttpClient;
//import org.apache.http.util.EntityUtils;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.*;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.io.ByteArrayInputStream;
//import java.io.InputStream;
//import java.util.HashMap;
//import java.util.Map;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@SpringBootTest
//public class ApiClientCallHelperTest {
//
//    @InjectMocks
//    private ApiClientCallHelper apiClientCallHelper;
//
//    @Mock
//    private CloseableHttpClient httpClient;
//
//    @Mock
//    private CloseableHttpResponse httpResponse;
//
//    @Mock
//    private HttpEntity httpEntity;
//
//    @Mock
//    private ObjectMapper objectMapper;
//
//    @Mock
//    private TimeSeriesMapper timeSeriesMapper;
//
//    @Mock
//    private Subscriber subscriber;
//
//    @Mock
//    StatusLine statusLine;
//
//    @BeforeEach
//    public void setup() {
//        MockitoAnnotations.openMocks(this);
//        apiClientCallHelper.registerSubscriber(subscriber);
//    }
//
//    @Test
//    public void testGetApiResponse_Success() throws Exception {
//        String url = "http://dummyurl.com";
//        String jsonResponse = "{\"key\":\"value\"}";
//        Map<String, Object> responseMap = new HashMap<>();
//        responseMap.put("key", "value");
//        ApiResponse expectedResponse = new ApiResponse();
//
//        InputStream inputStream = new ByteArrayInputStream(jsonResponse.getBytes());
//        ApiResponse response = TimeSeriesMapper.INSTANCE.toApiResponse(responseMap);
//
//
//        when(httpClient.execute(any(HttpGet.class))).thenReturn(httpResponse);
//        when(httpResponse.getStatusLine()).thenReturn(statusLine);
//        when(httpResponse.getStatusLine().getStatusCode()).thenReturn(200);
//        when(httpResponse.getEntity()).thenReturn(httpEntity);
//        when(httpEntity.getContent()).thenReturn(inputStream);
//        when(apiClientCallHelper.getApiResponse(any())).thenReturn(response);
//
//        ApiResponse actualResponse = apiClientCallHelper.getApiResponse(url);
//
//
//        assertNotNull(actualResponse);
//        assertEquals(expectedResponse, actualResponse);
//    }
//
//}
