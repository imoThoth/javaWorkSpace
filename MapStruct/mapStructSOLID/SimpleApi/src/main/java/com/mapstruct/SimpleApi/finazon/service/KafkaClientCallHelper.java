package com.mapstruct.SimpleApi.finazon.service;

import com.mapstruct.SimpleApi.finazon.messaging.MessageProducerContract;
import com.mapstruct.SimpleApi.finazon.messaging.MetaDataProducerProducer;
import com.mapstruct.SimpleApi.finazon.messaging.RawStockProducerProducer;
import com.mapstruct.SimpleApi.finazon.models.AlphaVantageExternalRequest;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class KafkaClientCallHelper {

//    private MetaDataProducerProducer kafkaMetaDataProducer;
//    private RawStockProducerProducer kafkaRawStockProducer;

    private MessageProducerContract messageProducer;
    private HTTPCallService httpCallService;
    private HttpResponseParser responseParser;
    @Value("api.alphaVantage.url")
    private String alphaVantageURL;

    @Autowired
    public KafkaClientCallHelper(MessageProducerContract messageProducer,
//                                 MetaDataProducerProducer kafkaMetaDataProducer,
//                                 RawStockProducerProducer kafkaRawStockProducer,
                                 HTTPCallService httpCallService,
                                 HttpResponseParser responseParser
        ) {

        this.messageProducer = messageProducer;
//        this.kafkaMetaDataProducer = kafkaMetaDataProducer;
//        this.kafkaRawStockProducer = kafkaRawStockProducer;
        this.httpCallService = httpCallService;
        this.responseParser = responseParser;
    }

    public ApiResponse fetchStockInformation(AlphaVantageExternalRequest alphaVantageExternalRequest) throws Exception {

        String stock = alphaVantageExternalRequest.getStockQuery();
        String alphaVantageUrlWithStockInfo = String.format(alphaVantageURL, stock);

        String callAlphaVantage = httpCallService.httpCallHelper(alphaVantageUrlWithStockInfo);

        ApiResponse alphaVanatageApiResponse = responseParser.alphaVantageResponseParser(callAlphaVantage);

        messageProducer.message("rawStockResponse", alphaVanatageApiResponse.toString());
        messageProducer.message("metaDataResponse", alphaVanatageApiResponse.toString());

//        kafkaRawStockProducer.sendRawStockMessage(alphaVanatageApiResponse);
//        kafkaMetaDataProducer.sendMetaData(alphaVanatageApiResponse.getMetaData());
        return alphaVanatageApiResponse;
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
//            kafkaProducerService.sendMessage(apiResponse);
//            kafkaProducerService.sendMetaData(apiResponse.getMetaData());
//
////                kafkaTemplate.send("rawStockResponse", apiResponse);
//
//        } else {
//            throw new RuntimeException("Failed to fetch data from Alpha Vantage API");
//        }
//        return apiResponse;
//    }
}
