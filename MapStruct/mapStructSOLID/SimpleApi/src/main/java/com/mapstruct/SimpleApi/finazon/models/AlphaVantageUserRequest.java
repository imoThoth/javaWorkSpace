package com.mapstruct.SimpleApi.finazon.models;

public class AlphaVantageUserRequest {

    private String stockName;

    public String getStockName(){
        return stockName;
    }

    public void setStockName(String stockName){
        this.stockName = stockName;
    }
}
