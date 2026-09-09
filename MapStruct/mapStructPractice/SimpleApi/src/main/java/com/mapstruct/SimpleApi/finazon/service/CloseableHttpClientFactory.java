package com.mapstruct.SimpleApi.finazon.service;

import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.stereotype.Service;

@Service
public class CloseableHttpClientFactory {
    public CloseableHttpClient get() {
        return HttpClients.createDefault();

    }
}
