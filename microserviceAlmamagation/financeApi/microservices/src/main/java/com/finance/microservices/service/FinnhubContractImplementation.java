package com.finance.microservices.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finance.microservices.httpServices.HttpCall;
import com.finance.microservices.models.finnhubModel.CurrentNews;
import com.finance.microservices.models.finnhubModel.StockQuotes;
import com.finance.microservices.models.finnhubModel.SymbolLookup;
import com.finance.microservices.httpServices.ApacheHttpCall;
import com.finance.microservices.models.generic.ApiJobModel;
import com.finance.microservices.models.userModel.UserInput;
import com.finance.microservices.service.scheduler.RedisJobQueueService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@Component
public class FinnhubContractImplementation implements FinnhubContract{

    @Value("${microservice.finnhub.apiKey}")
    private String FINNHUB_API_KEY;
    @Value("${microservice.finnhub.root.url}")
    private String FINNHUB_ROOT_URL;
    @Value("${microservice.finnhub.search}")
    private String FINNHUB_SEARCH_ENDPOINT;
    @Value("${microservice.finnhub.exchange}")
    private String FINNHUB_EXCHANGE_OPTION;
    @Value("${microservice.finnhub.token}")
    private String FINNHUB_TOKEN;
    @Value("${microservice.finnhub.quote}")
    private String FINNHUB_QUOTE_ENDPOINT;
    @Value("${microservice.finnhub.news}")
    private String FINNHUB_HISTORICAL_NEWS_ENDPOINT;
    private final HttpCall apacheHttpCall = new ApacheHttpCall();
    private ObjectMapper objectMapper = new ObjectMapper();
    @Autowired
    private RedisJobQueueService jobQueueService;

    @Override
    public SymbolLookup stockSymbolGetRequest(UserInput input) throws Exception {

        SymbolLookup formattedResponse;
        String stockSymbolUrl = FINNHUB_ROOT_URL + FINNHUB_SEARCH_ENDPOINT + input.getUserSymbolQuery()
                               + FINNHUB_EXCHANGE_OPTION + input.getUserOptionalExchangeQuery() + FINNHUB_TOKEN + FINNHUB_API_KEY;

        jobQueueService.addJobForSymbolLookUp(new ApiJobModel(stockSymbolUrl));

        String response =   apacheHttpCall.callApiViaUrl(stockSymbolUrl);
        formattedResponse = objectMapper.readValue(response, SymbolLookup.class);

        log.info("Stock Symbol Get Request. Successfully Added Job To Queue Service: {}. \n" +
                "Apache Http Call Response Length: {}", stockSymbolUrl, response.length());
        return formattedResponse;
    }

    @Override
    public StockQuotes stockQuoteGetRequest(UserInput input) throws Exception {
        StockQuotes formattedResponse;
        String stockQuoteQuery = FINNHUB_ROOT_URL + FINNHUB_QUOTE_ENDPOINT + input.getUserQuoteQuery() + FINNHUB_TOKEN + FINNHUB_API_KEY;

        jobQueueService.addJobForQuoteLookUp(new ApiJobModel(stockQuoteQuery));

        String response =   apacheHttpCall.callApiViaUrl(stockQuoteQuery);
        formattedResponse = objectMapper.readValue(response, StockQuotes.class);

        log.info("Stock Quote Get Request. Successfully Added Job To Queue Service: {}. \n" +
                "Apache Http Call Response Length: {}", stockQuoteQuery, response.length());
        return formattedResponse;
    }

    @Override
    public List<CurrentNews> companyNewsUpdatesGetRequest(UserInput input) throws Exception {
        List<CurrentNews> formattedResponse;
        String fromDate = "2024-05-31";
        String toDate = input.getUserToDateQuery();
        String newsSymbolUrl = FINNHUB_ROOT_URL + FINNHUB_HISTORICAL_NEWS_ENDPOINT + input.getUserQuoteQuery() +
                  "&from=" + fromDate  + "&to=" + toDate + FINNHUB_TOKEN + FINNHUB_API_KEY;

        jobQueueService.addJobForCompanyNewsLookUp(new ApiJobModel(newsSymbolUrl));

        String response =   apacheHttpCall.callApiViaUrl(newsSymbolUrl);
        formattedResponse = objectMapper.readValue(response, new TypeReference<>() {});

        log.info("Company News Get Request. Successfully Added Job To Queue Service: {}. \n" +
                "Apache Http Call Response Length: {}", newsSymbolUrl, response.length());

        return formattedResponse;
    }

}
