package com.finance.microservices.models.userModel;


/**
 * POJO template for user request and response when making a connection to in-house controller
 */
public class UserInput {

    private String userSymbolQuery;
    private String userQuoteQuery;
    private String userOptionalExchangeQuery;
    private String userToDateQuery;

    public String getUserSymbolQuery() {
        return this.userSymbolQuery;
    }

    public void setUserSymbolQuery(String userSymbolQuery) {
        this.userSymbolQuery = userSymbolQuery;
    }

    public String getUserQuoteQuery() {
        return this.userQuoteQuery;
    }

    public void setUserQuoteQuery(String userQuoteQuery) {
        this.userQuoteQuery = userQuoteQuery;
    }

    public String getUserOptionalExchangeQuery() {
        return this.userOptionalExchangeQuery;
    }

    public void setUserOptionalExchangeQuery(String userOptionalExchangeQuery) {
        this.userOptionalExchangeQuery = userOptionalExchangeQuery;
    }

    public String getUserToDateQuery() {
        return this.userToDateQuery;
    }

    public void setUserToDateQuery(String userToDateQuery) {
        this.userToDateQuery = userToDateQuery;
    }
}
