package com.mapstruct.SimpleApi.starWars.service;

import com.mapstruct.SimpleApi.starWars.models.StarWarsExternalRequest;
import com.mapstruct.SimpleApi.starWars.models.StarWarsUserRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

//Creates a mapper for conversion
//converts user request into suitable format for api

/**
 * Mapper
 * -Expects a source object as a parameter and returns a target object
 * -Marks interface as mapping, and calls mapstruct processor to begin
 */
@Mapper(componentModel = "spring")
public interface StarWarsMapperService {

//    StarWarsMapperService STAR_WARS_MAPPER_INSTANCE = Mappers.getMapper(StarWarsMapperService.class);

    /**
     * @Mapping specifies requestedCharacterName in StarWarsUserRequest
     * is mapped to the query field in StarWarsExternalRequest
     */
    @Mapping(source = "requestCharacterName", target = "query")
    StarWarsExternalRequest modifyToClient(StarWarsUserRequest userRequest);

}
