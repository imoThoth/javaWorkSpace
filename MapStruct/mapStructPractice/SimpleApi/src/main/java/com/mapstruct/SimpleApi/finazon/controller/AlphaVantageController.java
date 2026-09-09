package com.mapstruct.SimpleApi.finazon.controller;

import com.mapstruct.SimpleApi.finazon.mapper.AlphaVantageMapper;
import com.mapstruct.SimpleApi.finazon.models.AlphaVantageExternalRequest;
import com.mapstruct.SimpleApi.finazon.models.AlphaVantageUserRequest;
import com.mapstruct.SimpleApi.finazon.models.alphaVantageResponse.ApiResponse;
import com.mapstruct.SimpleApi.finazon.service.AlphaVantageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/finance")
public class AlphaVantageController {

    @Autowired
    private AlphaVantageMapper mapper;

    @Autowired
    private AlphaVantageService apiCallService;

    /**
     * @param userRequest
     * @return
     */
    @PostMapping("/stock")
    public ApiResponse getStockInformation(@RequestBody AlphaVantageUserRequest userRequest) throws Exception {

        AlphaVantageExternalRequest externalRequest = mapper.modifyToUser(userRequest);
        return  apiCallService.fetchStockData(externalRequest);

    }
}
