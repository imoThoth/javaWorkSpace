package com.finance.microservices.models.generic;

import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;
import java.util.Random;

@Slf4j
public class ApiJobModel implements Serializable {

    private String url;
    private String payload;
    private String id;

    //TODO - Add Enum to check if a job is scheduled

    public ApiJobModel() {
        this.id = generateJobId();
    }

    public ApiJobModel(String url) {
        this.url = url;
        this.id = generateJobId();
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }

    public String getId(){
        return id;
    }

    private String generateJobId(){
        Random randomGenerator = new Random();
        char randomChar = (char)(randomGenerator.nextInt(26) + 'A');
        int genrateRandomNum = randomGenerator.nextInt(900) + 100;
        return String.valueOf(randomChar) + genrateRandomNum;
    }
}
