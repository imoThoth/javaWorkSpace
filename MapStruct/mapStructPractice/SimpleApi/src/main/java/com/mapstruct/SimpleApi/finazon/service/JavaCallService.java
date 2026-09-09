package com.mapstruct.SimpleApi.finazon.service;

import com.mapstruct.SimpleApi.finazon.exception.FailedToFetchDataException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

@Service
public class JavaCallService implements HttpCall {

    public String httpCallHelper(String url) throws Exception{

        StringBuilder alphaVantageResponse = new StringBuilder();

        //Creating connection to alpha vantage server
        URL urlLink = new URL(url);
        HttpURLConnection connection = (HttpURLConnection) urlLink.openConnection();
        connection.setRequestMethod("GET");
        connection.connect();
        int responseCode = connection.getResponseCode();

        if(responseCode != 200) {
            throw new FailedToFetchDataException("HttpResponse Code " + responseCode);
        }

        extractedResponse(urlLink, alphaVantageResponse);

        return alphaVantageResponse.toString();
    }

    private static void extractedResponse(URL urlLink, StringBuilder alphaVantageResponse) throws IOException {
        //Receiving data from the alpha vantageServer
        Scanner scanner = new Scanner(urlLink.openStream());

        while (scanner.hasNext()){
            alphaVantageResponse.append(scanner.nextLine());
        }
        scanner.close();
    }
}
