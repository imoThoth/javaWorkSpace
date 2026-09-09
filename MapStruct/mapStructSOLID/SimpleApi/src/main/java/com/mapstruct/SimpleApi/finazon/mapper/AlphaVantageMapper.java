package com.mapstruct.SimpleApi.finazon.mapper;

import com.mapstruct.SimpleApi.finazon.models.AlphaVantageExternalRequest;
import com.mapstruct.SimpleApi.finazon.models.AlphaVantageUserRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AlphaVantageMapper {

    @Mapping(source = "stockName", target = "stockQuery")
    AlphaVantageExternalRequest modifyToUser(AlphaVantageUserRequest alphaVantageUserRequest);
}
