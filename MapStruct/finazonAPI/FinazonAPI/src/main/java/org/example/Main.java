package org.example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.example.Model.ApiResponse;
import org.example.mapper.ApiResponseMapper;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Map;

public class Main {
    private static final String BASE_URL = "https://www.alphavantage.co/query"; // Replace with actual API base URL
    private static final String API_KEY = "SDYWH6G8OXCUEN8V"; // Replace with your actual API key

    public static void main(String[] args) {

        // Define the function and symbol you want to fetch data for
        String function = "TIME_SERIES_DAILY";
        String symbol = "AAPL";

        // Construct the full URL with query parameters
        String url = String.format("%s?function=%s&symbol=%s&apikey=%s", BASE_URL, function, symbol, API_KEY);

        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {

            // Construct the HTTP GET request
            HttpGet request = new HttpGet(url);

            // Execute the request
            HttpResponse response = httpClient.execute(request);

            // Process the response
            if (response.getStatusLine().getStatusCode() == 200) {
                String jsonResponse = EntityUtils.toString(response.getEntity());

                // Parse JSON response to Map
                ObjectMapper objectMapper = new ObjectMapper();
                Map<String, Object> responseMap = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {});

                // Use MapStruct to convert Map to ApiResponse
                ApiResponse apiResponse = ApiResponseMapper.INSTANCE.toApiResponse(responseMap);

//                apiResponse.getTimeSeriesDaily().get(a).

                // Print the ApiResponse
                System.out.println("Response: " + apiResponse);
            } else {
                System.out.println("Failed to fetch data. HTTP error code: " + response.getStatusLine().getStatusCode());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}