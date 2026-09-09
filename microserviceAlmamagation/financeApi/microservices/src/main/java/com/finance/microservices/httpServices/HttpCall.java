package com.finance.microservices.httpServices;

public interface HttpCall {

    public String callApiViaUrl(String url) throws Exception;
}
