package com.mapstruct.SimpleApi.starWars.models;

//represents output model used to query api
public class StarWarsExternalRequest {

    private String query;

    public String getQuery(){
        return query;
    }

    public void setQuery(String userQuery){
        this.query = userQuery;
    }
}
