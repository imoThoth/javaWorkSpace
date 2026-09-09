package com.mapstruct.SimpleApi.starWars.models;

//Represents input model
public class StarWarsUserRequest {

    private String requestCharacterName;

    public String getRequestCharacterName() {
        return requestCharacterName;
    }

    public void setRequestCharacterName(String requestCharacterName) {
        this.requestCharacterName = requestCharacterName;
    }
}
