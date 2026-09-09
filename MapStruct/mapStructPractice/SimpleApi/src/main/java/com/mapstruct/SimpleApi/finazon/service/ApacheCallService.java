package com.mapstruct.SimpleApi.finazon.service;

import com.mapstruct.SimpleApi.finazon.exception.FailedToFetchDataException;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.function.Supplier;

//@Slf4j
@Service
public class ApacheCallService implements HttpCall {

//    private final Supplier<CloseableHttpClient> closeableHttpClientSupplier;
    private final CloseableHttpClientFactory closeableHttpClientFactory ;

    @Autowired
    public ApacheCallService(CloseableHttpClientFactory closeableHttpClientFactory) {
        this.closeableHttpClientFactory = closeableHttpClientFactory;
    }


    public String httpCallHelper(String url) throws Exception {

        HttpResponse response;
        String apiResponse;

        try (CloseableHttpClient httpClient = closeableHttpClientFactory.get()){
            HttpGet request = new HttpGet(url);
            response = httpClient.execute(request);
        }

        if (response.getStatusLine().getStatusCode() != 200) {
            throw new FailedToFetchDataException("Error Receiving Data From API");
        }

        apiResponse = EntityUtils.toString(response.getEntity());

        return apiResponse;
    }
}
