package com.mapstruct.SimpleApi.finazon.mapper;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.MetaData;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.OHLC;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.Map;

@Mapper
public interface TimeSeriesMapper {

    TimeSeriesMapper INSTANCE = Mappers.getMapper(TimeSeriesMapper.class);

    @Mapping(source = "Meta Data", target = "metaData", qualifiedByName = "mapMetaData")
    @Mapping(source = "Time Series (Daily)", target = "dailyTimeSeries", qualifiedByName = "mapTimeSeriesDaily")
    ApiResponse toApiResponse(Map<String, Object> map);

    @Named("mapMetaData")
    default MetaData mapMetaData(Object value) {
        return new ObjectMapper().convertValue(value, MetaData.class);
    }

    @Named("mapTimeSeriesDaily")
    default Map<String, OHLC> mapTimeSeriesDaily(Object value) {
        return new ObjectMapper().convertValue(value, new TypeReference<Map<String, OHLC>>() {});
    }
}
