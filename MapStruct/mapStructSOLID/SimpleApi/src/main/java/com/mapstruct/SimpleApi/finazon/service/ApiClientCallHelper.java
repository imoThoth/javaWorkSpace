//package com.mapstruct.SimpleApi.finazon.service;
//
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.mapstruct.SimpleApi.finazon.exception.FailedInputOutputException;
//import com.mapstruct.SimpleApi.finazon.exception.FailedToFetchDataException;
//import com.mapstruct.SimpleApi.finazon.mapper.TimeSeriesMapper;
//import com.mapstruct.SimpleApi.finazon.messaging.Publisher;
//import com.mapstruct.SimpleApi.finazon.messaging.Subscriber;
//import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
//import org.apache.http.HttpResponse;
//import org.apache.http.client.methods.HttpGet;
//import org.apache.http.impl.client.CloseableHttpClient;
//import org.apache.http.impl.client.HttpClients;
//import org.apache.http.util.EntityUtils;
//import org.springframework.stereotype.Service;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//
//@Service
//public class ApiClientCallHelper implements Publisher {
//
//    private final List<Subscriber> subscribers = new ArrayList<>();
//
//    @Override
//    public void registerSubscriber(Subscriber subscriber) {
//        subscribers.add(subscriber);
//    }
//
//    @Override
//    public void removeSubscriber(Subscriber subscriber) {
//        subscribers.remove(subscriber);
//    }
//
//    @Override
//    public void notifySubscribers(String  apiResponse) {
//        for (Subscriber subscriber : subscribers) {
//            subscriber.update(apiResponse);
//        }
//    }
//
//    public ApiResponse getApiResponse(String url) throws FailedInputOutputException {
//        ApiResponse apiResponse;
//        Map<String, Object> responseMap;
//        try(CloseableHttpClient httpClient = HttpClients.createDefault()){
//            HttpGet request = new HttpGet(url);
//            HttpResponse response = httpClient.execute(request);
//
//            if (response.getStatusLine().getStatusCode() == 200) {
//                String jsonResponse = EntityUtils.toString(response.getEntity());
//                ObjectMapper objectMapper = new ObjectMapper();
//                responseMap = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {});
//                apiResponse = TimeSeriesMapper.INSTANCE.toApiResponse(responseMap);
//                notifySubscribers(apiResponse.toString());
//            } else {
//                throw new FailedToFetchDataException("Failed to fetch data from Alpha Vantage API");
//            }
//
//        }catch (IOException e){
//            throw new FailedInputOutputException("Failed to input out operations");
//        }
//
//        return apiResponse;
//    }
//
//}
