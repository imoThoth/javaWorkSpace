package com.mapstruct.SimpleApi.finazon.models;

public class AlphaVantageExternalRequest {

    private String stockQuery;

    public String getStockQuery(){
        return stockQuery;
    }

    public void setStockQuery(String stockQuery){
        this.stockQuery = stockQuery;
    }
}
