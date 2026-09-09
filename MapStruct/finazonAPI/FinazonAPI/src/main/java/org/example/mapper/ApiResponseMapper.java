package org.example.mapper;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.Model.ApiResponse;
import org.example.Model.DailyData;
import org.example.Model.MetaData;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.util.Map;

@Mapper
public interface ApiResponseMapper {

    ApiResponseMapper INSTANCE = Mappers.getMapper(ApiResponseMapper.class);

    @Mapping(source = "Meta Data", target = "metaData", qualifiedByName = "mapMetaData")
    @Mapping(source = "Time Series (Daily)", target = "timeSeriesDaily", qualifiedByName = "mapTimeSeriesDaily")
    ApiResponse toApiResponse(Map<String, Object> map);

    @Named("mapMetaData")
    default MetaData mapMetaData(Object value) {
        return new ObjectMapper().convertValue(value, MetaData.class);
    }

    @Named("mapTimeSeriesDaily")
    default Map<String, DailyData> mapTimeSeriesDaily(Object value) {
        return new ObjectMapper().convertValue(value, new TypeReference<Map<String, DailyData>>() {});
    }
}
