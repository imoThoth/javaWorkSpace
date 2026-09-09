package com.mapstruct.SimpleApi.starWars.service;

import com.mapstruct.SimpleApi.starWars.models.StarWarsExternalRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class StarWarsService {

    @Autowired
    private RestTemplate restTemplate;

    public Object fetchStarWarsCharacter(StarWarsExternalRequest request) {
        String url = "https://swapi.dev/api/people/?search=" + request.getQuery();
        return restTemplate.getForObject(url, Object.class);
    }
}
