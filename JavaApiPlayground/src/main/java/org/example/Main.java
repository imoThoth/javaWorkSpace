package org.example;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.finhub.model.*;
import org.example.httpClient.ApacheHttpClient;

import java.util.List;

public class Main {

    public static void main(String[] args) throws JsonProcessingException {

        ApacheHttpClient httpClient = new ApacheHttpClient();

        String userQuery = "apple";
        String quoteSymbol = "AAPL";
        String optionalExchange = "US";
        String userToken = "cks4gv9r01qstsqsq8ogcks4gv9r01qstsqsq8p0";

        ObjectMapper objectMapper = new ObjectMapper();

        //Quick company description
        String finhubSymbolLookup = "https://finnhub.io/api/v1/search?q=" + userQuery + "&exchange=" + optionalExchange + "&token=" + userToken ;
        String symbolLookupJson = httpClient.getHttpResponse(finhubSymbolLookup); 
        SymbolLookup userSymbol = objectMapper.readValue(symbolLookupJson, SymbolLookup.class);

        //Quick Stock Quotes
        String finhubQuoteLookup = "https://finnhub.io/api/v1/quote?symbol=" + quoteSymbol + "&token=" + userToken; //TODO would need constant polling
        String stockQuotesJson = httpClient.getHttpResponse(finhubQuoteLookup);
        StockQuotes userStockQuotes = objectMapper.readValue(stockQuotesJson, StockQuotes.class);

        //1 Year Historical News
        String fromDate = "2024-01-31";
        String toDate = "2025-01-27";
        String finhubCompanyNews = "https://finnhub.io/api/v1/company-news?symbol=" + quoteSymbol + "&from=" + fromDate + "&to=" + toDate + "&token=" + userToken;
        String companyUpdatesJson = httpClient.getHttpResponse(finhubCompanyNews);
        List<CurrentNews> companyNews = objectMapper.readValue(companyUpdatesJson, new TypeReference<List<CurrentNews>>() {});

    }
}
