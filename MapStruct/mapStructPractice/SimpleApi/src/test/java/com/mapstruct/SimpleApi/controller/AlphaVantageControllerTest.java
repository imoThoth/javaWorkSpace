//package com.mapstruct.SimpleApi.controller;
//
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.mapstruct.SimpleApi.finazon.controller.AlphaVantageController;
//import com.mapstruct.SimpleApi.finazon.mapper.AlphaVantageMapper;
//import com.mapstruct.SimpleApi.finazon.mapper.TimeSeriesMapper;
//import com.mapstruct.SimpleApi.finazon.models.AlphaVantageExternalRequest;
//import com.mapstruct.SimpleApi.finazon.models.AlphaVantageUserRequest;
//import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
//import com.mapstruct.SimpleApi.finazon.service.AlphaVantageService;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.setup.MockMvcBuilders;
//
//import java.util.Map;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.hamcrest.Matchers.is;
//
//public class AlphaVantageControllerTest {
//
//    private MockMvc mockMvc;
//
//    @Mock
//    private AlphaVantageMapper mapper;
//
//    @Mock
//    private AlphaVantageService apiCallService;
//
//    @InjectMocks
//    private AlphaVantageController alphaVantageController;
//
//    @BeforeEach
//    public void setup() {
//        MockitoAnnotations.openMocks(this);
//        mockMvc = MockMvcBuilders.standaloneSetup(alphaVantageController).build();
//    }
//
//    @Test
//    public void testGetStockInformation() throws Exception {
//        AlphaVantageUserRequest userRequest = new AlphaVantageUserRequest();
//        AlphaVantageExternalRequest externalRequest = new AlphaVantageExternalRequest();
//
//        // Mock the expected ApiResponse
//        String jsonResponse = "{\"Meta Data\": {\"1. Information\": \"Daily Prices (open, high, low, close) and Volumes\", \"2. Symbol\": \"AAPL\", \"3. Last Refreshed\": \"2024-08-01\", \"4. Output Size\": \"Compact\", \"5. Time Zone\": \"US/Eastern\"}, \"Time Series (Daily)\": {\"2024-08-01\": {\"1. open\": \"224.3700\", \"2. high\": \"224.4800\", \"3. low\": \"223.1200\", \"4. close\": \"224.0700\", \"5. volume\": \"1200000\"}}}";
//        Map<String, Object> responseMap = new ObjectMapper().readValue(jsonResponse, new TypeReference<Map<String, Object>>() {});
//
//        ApiResponse expectedResponse = TimeSeriesMapper.INSTANCE.toApiResponse(responseMap);
//
//        when(mapper.modifyToUser(any(AlphaVantageUserRequest.class))).thenReturn(externalRequest);
//        when(apiCallService.fetchStockData(any(AlphaVantageExternalRequest.class))).thenReturn(expectedResponse);
//
//        mockMvc.perform(post("/finance/stock")
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content("{\"someField\":\"someValue\"}"))
//                .andExpect(status().isOk())
//                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
//                .andExpect(jsonPath("$.Meta Data.1. Information", is("Daily Prices (open, high, low, close) and Volumes")))
//                .andExpect(jsonPath("$.Meta Data.2. Symbol", is("AAPL")))
//                .andExpect(jsonPath("$.Meta Data.3. Last Refreshed", is("2024-08-01")))
//                .andExpect(jsonPath("$.Meta Data.4. Output Size", is("Compact")))
//                .andExpect(jsonPath("$.Meta Data.5. Time Zone", is("US/Eastern")))
//                .andExpect(jsonPath("$.Time Series (Daily).2024-08-01.1. open", is("224.3700")))
//                .andExpect(jsonPath("$.Time Series (Daily).2024-08-01.2. high", is("224.4800")))
//                .andExpect(jsonPath("$.Time Series (Daily).2024-08-01.3. low", is("223.1200")))
//                .andExpect(jsonPath("$.Time Series (Daily).2024-08-01.4. close", is("224.0700")))
//                .andExpect(jsonPath("$.Time Series (Daily).2024-08-01.5. volume", is("1200000")));
//    }
//}
