package com.finance.microservices.httpServices;

import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.ParseException;
import org.apache.hc.core5.http.io.entity.EntityUtils;

import java.io.IOException;

@Slf4j
public class ApacheHttpCall implements HttpCall  {

    @Override
    public String callApiViaUrl(String url) {

        CloseableHttpClient httpClient = HttpClients.createDefault();
        String result;

        result = executeHttpRequest(url, httpClient);

        return result;
    }

    private static String executeHttpRequest(String url, CloseableHttpClient httpClient) {
       //TODO - update to use StringBuilder or ByteStream
        CloseableHttpResponse response = null;
        String result = new String();

        try {
            // Create HTTP GET request
            HttpGet request = new HttpGet(url);

            // Execute the request and get response
            response = httpClient.execute(request);

            // Print response status code
            log.info("URL: {} . Http Response Status Code: {}. ", url, response.getCode());

            // Process the response entity
            HttpEntity entity = response.getEntity();
            if (entity != null) {
                result = EntityUtils.toString(entity);
                log.info("Successfully Received Content For URL: {} ", url);
            }

        } catch (IOException e) {
            log.info("Error Occured While Making Request For URL: {}. Error Message: {} ", url, e.getMessage());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException ex) {
                log.info("Passed Down Exception For Error Occurring in URL: {}. Error Message: {} ", url, ex.getMessage());
            }
        }
        return result;
    }
}
