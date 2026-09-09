package com.mapstruct.SimpleApi.finazon.service;

import com.mapstruct.SimpleApi.finazon.models.AlphaVantageExternalRequest;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;

public interface ApiServiceCall {

    ApiResponse alphaVantageCall(AlphaVantageExternalRequest requestStock) throws Exception;
}
