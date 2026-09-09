package com.mapstruct.SimpleApi.starWars.controller;

import com.mapstruct.SimpleApi.starWars.models.StarWarsExternalRequest;
import com.mapstruct.SimpleApi.starWars.models.StarWarsUserRequest;
import com.mapstruct.SimpleApi.starWars.service.StarWarsMapperService;
import com.mapstruct.SimpleApi.starWars.service.StarWarsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/starwars")
public class StarWarsController {

    @Autowired
    private StarWarsMapperService service;

    @Autowired
    private StarWarsService apiService;

    //Converts StarWarsUserRequest to a StarWarsExternalRequest
    //and fetches data from the SWAPI
    @PostMapping("/character")
    public Object getStarWarsCharacter(@RequestBody StarWarsUserRequest userCharacter){

        StarWarsExternalRequest externalRequest = service.modifyToClient(userCharacter);
        return apiService.fetchStarWarsCharacter(externalRequest);

    }
}
