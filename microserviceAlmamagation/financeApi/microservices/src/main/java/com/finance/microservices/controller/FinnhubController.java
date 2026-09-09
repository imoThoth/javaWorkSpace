package com.finance.microservices.controller;

import exceptions.InvalidUserInput;
import com.finance.microservices.models.finnhubModel.CurrentNews;
import com.finance.microservices.models.finnhubModel.StockQuotes;
import com.finance.microservices.models.finnhubModel.SymbolLookup;
import com.finance.microservices.service.FinnhubContractImplementation;
import com.finance.microservices.models.userModel.UserInput;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping(path = "/api/finnhub")
public class FinnhubController {

    private final FinnhubContractImplementation serviceCallTo;

    @Autowired
    public FinnhubController(FinnhubContractImplementation serviceCallTo){
        this.serviceCallTo = serviceCallTo;
    }

    @GetMapping("/symbolLookup")
    public SymbolLookup retrieveCompanyDetails(@RequestBody UserInput userInput) throws Exception {
        log.info("Received Input From Symbol Lookup Endpoint. UserInput: {} ", userInput.getUserSymbolQuery());
        if(userInput.getUserSymbolQuery() == null){
            throw new InvalidUserInput("FinhubController Symbol Lookup cannot have a null userRequestSymbol");
        }
        return serviceCallTo.stockSymbolGetRequest(userInput);
    }

    @GetMapping("/stockQuotes")
    public StockQuotes retrieveStockQuotes(@RequestBody UserInput userInput) throws Exception {
        log.info("Received Input From Stock Quotes Endpoint. UserInput: {} ", userInput.getUserQuoteQuery());
        if(userInput.getUserSymbolQuery() == null){
            throw new InvalidUserInput("FinhubController stock quotes cannot have a null userRequestSymbol '{}'");
        }
        return serviceCallTo.stockQuoteGetRequest(userInput);
    }

    @GetMapping("/news")
    public List<CurrentNews> retrieveCompanyRealTimeNews(@RequestBody UserInput userInput) throws Exception {
        log.info("Received Input From Company News Endpoint. UserInput: {} ", userInput.getUserQuoteQuery());
        if(userInput.getUserQuoteQuery() == null){
            throw new InvalidUserInput("FinhubController company news retrieval cannot have a null userQuoteQuery");
        }
        return serviceCallTo.companyNewsUpdatesGetRequest(userInput);
    }
}
