package org.example.Model;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public class ApiResponse {
    @JsonProperty("Meta Data")
    private MetaData metaData;
    @JsonProperty("Time Series (Daily)")
    private Map<String, DailyData> timeSeriesDaily;

    public MetaData getMetaData() {
        return metaData;
    }

    public void setMetaData(MetaData metaData) {
        this.metaData = metaData;
    }

    public Map<String, DailyData> getTimeSeriesDaily() {
        return timeSeriesDaily;
    }

    public void setTimeSeriesDaily(Map<String, DailyData> timeSeriesDaily) {
        this.timeSeriesDaily = timeSeriesDaily;
    }

    @Override
    public String toString() {
        return "ApiResponse{" +
                "metaData=" + metaData +
                ", timeSeriesDaily=" + timeSeriesDaily +
                '}';
    }
}


