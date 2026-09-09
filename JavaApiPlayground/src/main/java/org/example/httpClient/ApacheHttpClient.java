package org.example.httpClient;

import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.HttpEntity;
import org.apache.hc.core5.http.ParseException;
import org.apache.hc.core5.http.io.entity.EntityUtils;

import java.io.IOException;

public class ApacheHttpClient {

    public String getHttpResponse(String url) {

        CloseableHttpClient httpClient = HttpClients.createDefault();
        CloseableHttpResponse response = null;
        String result = new String();

        try {
            // Create HTTP GET request
            HttpGet request = new HttpGet(url);

            // Execute the request and get response
            response = httpClient.execute(request);

            // Print response status code
            System.out.println("Response Code: " + response.getCode());

            // Process the response entity
            HttpEntity entity = response.getEntity();
            if (entity != null) {
                result = EntityUtils.toString(entity);
                System.out.println("Response Content: \n" + result);
            }

        } catch (IOException e) {
            System.err.println("An error occurred while making the request: " + e.getMessage());
        } catch (ParseException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                if (response != null) {
                    response.close();
                }
                httpClient.close();
            } catch (IOException ex) {
                System.err.println("Error while closing resources: " + ex.getMessage());
            }
        }

        return result;
    }
}
