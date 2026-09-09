package com.finance.microservices.models.finnhubModel;

/**
 * POJO class for Received Metadata from a symbol
 */
public class SymbolResult {

    private String description;
    private String displaySymbol;
    private String symbol;
    private String type;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDisplaySymbol() {
        return displaySymbol;
    }

    public void setDisplaySymbol(String displaySymbol) {
        this.displaySymbol = displaySymbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "SymbolResult{" +
                "description='" + description + '\'' +
                ", displaySymbol='" + displaySymbol + '\'' +
                ", symbol='" + symbol + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
