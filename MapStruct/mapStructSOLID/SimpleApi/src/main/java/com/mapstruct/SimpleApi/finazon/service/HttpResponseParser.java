package com.mapstruct.SimpleApi.finazon.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mapstruct.SimpleApi.finazon.mapper.TimeSeriesMapper;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
public class HttpResponseParser {

    public ApiResponse alphaVantageResponseParser(String response) throws JsonProcessingException {

        ApiResponse apiResponse;
        Map<String, Object> responseMap;

        ObjectMapper objectMapper = new ObjectMapper();
        responseMap = objectMapper.readValue(response, new TypeReference<Map<String, Object>>() {});
        apiResponse = TimeSeriesMapper.INSTANCE.toApiResponse(responseMap);

        return apiResponse;
    }
}
