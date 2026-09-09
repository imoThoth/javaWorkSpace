package com.mapstruct.SimpleApi.finazon.service;

import com.mapstruct.SimpleApi.finazon.messaging.MessageProducerContract;
import com.mapstruct.SimpleApi.finazon.models.AlphaVantageExternalRequest;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaClientCallHelper implements ApiServiceCall {

    private MessageProducerContract messageProducer;
    private MessageProducerContract metaDatamessageProducer;
    private ApacheCallService apacheCallService;
    private JavaCallService javaCallService;
    private HttpResponseParser responseParser;
    @Value("${api.alphaVantage.url}")
    private String alphaVantageURL;

    @Autowired
    public KafkaClientCallHelper(
                                 @Qualifier("rawStockProducer") MessageProducerContract messageProducer,
                                 @Qualifier("metaDataProducer") MessageProducerContract metaDataMessageProducer,
                                 ApacheCallService apacheCallService,
                                 HttpResponseParser responseParser,
                                 JavaCallService javaCallService
        ) {

        this.messageProducer = messageProducer;
        this.metaDatamessageProducer = metaDataMessageProducer;
        this.apacheCallService = apacheCallService;
        this.responseParser = responseParser;
        this.javaCallService = javaCallService;
    }

    @Override
    public ApiResponse alphaVantageCall(AlphaVantageExternalRequest alphaVantageExternalRequest) throws Exception {

        String stock = alphaVantageExternalRequest.getStockQuery();
        String alphaVantageUrlWithStockInfo = String.format("https://www.alphavantage.co/query?function=TIME_SERIES_DAILY&symbol=%s&apikey=SDYWH6G8OXCUEN8V", stock);

        String callAlphaVantage = getCallService(stock).httpCallHelper(alphaVantageURL);

        ApiResponse alphaVanatageApiResponse = responseParser.alphaVantageResponseParser(callAlphaVantage);

        messageProducer.message("rawStockResponse", alphaVanatageApiResponse.toString());
        metaDatamessageProducer.message("metaDataResponse", alphaVanatageApiResponse.toString());

//        kafkaRawStockProducer.sendRawStockMessage(alphaVanatageApiResponse);
//        kafkaMetaDataProducer.sendMetaData(alphaVanatageApiResponse.getMetaData());
        return alphaVanatageApiResponse;
    }

    private HttpCall getCallService(String stock){

        if(stock.length() < 100){
            return apacheCallService;
        }

        return javaCallService;
    }


}




    //API RESPONSE WITHOUT USING SINGLE RESPONSIBILITY PRINCIPLE
//    public ApiResponse fetchStockInformation(AlphaVantageExternalRequest externalStockRequest) throws Exception {
//        String stock = externalStockRequest.getStockQuery();
//        String url = String.format("https://www.alphavantage.co/query?function=TIME_SERIES_DAILY&symbol=%s&apikey=SDYWH6G8OXCUEN8V", stock);
//        Map<String, Object> responseMap;
//        ApiResponse apiResponse = new ApiResponse();
//
//        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
//            HttpGet request = new HttpGet(url);
//            HttpResponse response = httpClient.execute(request);
//
//            apiResponse = getApiResponse(response);
//        }
//
//        return apiResponse;
//    }
//
//
//    private ApiResponse getApiResponse(HttpResponse response) throws IOException {
//        ApiResponse apiResponse;
//        Map<String, Object> responseMap;
//        if (response.getStatusLine().getStatusCode() == 200) {
//            String jsonResponse = EntityUtils.toString(response.getEntity());
//            ObjectMapper objectMapper = new ObjectMapper();
//            responseMap = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {});
//            apiResponse = TimeSeriesMapper.INSTANCE.toApiResponse(responseMap);
////                kafkaTemplate.send("rawStockResponse", "Sending Message:  -From Client Call Helper :)🥳🥳🥳🥳");
//
//            // Publish the ApiResponse to Kafka topic
////            kafkaProducerService.sendMessage(apiResponse);
////            kafkaProducerService.sendMetaData(apiResponse.getMetaData());
//
////                kafkaTemplate.send("rawStockResponse", apiResponse);
//
//        } else {
//            throw new RuntimeException("Failed to fetch data from Alpha Vantage API");
//        }
//        return apiResponse;
//    }
//}
