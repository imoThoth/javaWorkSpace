package com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class ApiResponse {
    @JsonProperty("Meta Data")
    private MetaData metaData;
    @JsonProperty("Time Series (Daily)")
    private Map<String, OHLC> dailyTimeSeries;

    public MetaData getMetaData() {
        return metaData;
    }

    public void setMetaData(MetaData metaData) {
        this.metaData = metaData;
    }

    public Map<String, OHLC> getDailyTimeSeries() {
        return dailyTimeSeries;
    }

    public void setDailyTimeSeries(Map<String, OHLC> dailyTimeSeries) {
        this.dailyTimeSeries = dailyTimeSeries;
    }

    @Override
    public String toString() {
        return "ApiResponse{" +
                "metaData=" + metaData +
                ", dailyTimeSeries=" + dailyTimeSeries +
                '}';
    }
}
