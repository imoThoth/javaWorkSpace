package com.mapstruct.SimpleApi.finazon.service;

import com.mapstruct.SimpleApi.finazon.exception.FailedToFetchDataException;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.stereotype.Service;

//@Slf4j
@Service
public class HTTPCallService {

    public String httpCallHelper(String url) throws Exception{

        HttpResponse response;
        String apiResponse;

        try(CloseableHttpClient httpClient = HttpClients.createDefault()){
            HttpGet request = new HttpGet(url);
            response = httpClient.execute(request);
        }

        if(response.getStatusLine().getStatusCode() != 200){
            throw new FailedToFetchDataException("Error Receiving Data From API");
        }

         apiResponse = EntityUtils.toString(response.getEntity());

//        log.info("Received Response: {}" , apiResponse);

        return apiResponse;
    }

}
