package com.finance.microservices.service;

import com.finance.microservices.models.finnhubModel.CurrentNews;
import com.finance.microservices.models.finnhubModel.StockQuotes;
import com.finance.microservices.models.finnhubModel.SymbolLookup;
import com.finance.microservices.models.userModel.UserInput;

import java.util.List;

public interface FinnhubContract {

    SymbolLookup stockSymbolGetRequest(UserInput input) throws Exception;

    StockQuotes stockQuoteGetRequest(UserInput input) throws Exception;

    List<CurrentNews> companyNewsUpdatesGetRequest(UserInput input) throws Exception;
}
