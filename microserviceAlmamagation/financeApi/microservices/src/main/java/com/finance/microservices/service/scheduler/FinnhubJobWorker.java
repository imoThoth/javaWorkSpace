package com.finance.microservices.service.scheduler;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.finance.microservices.httpServices.ApacheHttpCall;
import com.finance.microservices.models.finnhubModel.CurrentNews;
import com.finance.microservices.models.finnhubModel.StockQuotes;
import com.finance.microservices.models.finnhubModel.SymbolLookup;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Service
public class FinnhubJobWorker {

    /**
     * Jackson uses TypeReference to figure out what the object type is at runtime
     * Object type is erased when the application is compiled, research type erasure
     */

    /***
     * Update class to use Threads and Concurrency, and use CompleteableFuture
     */

    private RedisJobQueueService jobQueueService;
    private final ApacheHttpCall apacheHttpCall = new ApacheHttpCall();
    private ObjectMapper objectMapper;
    private FinnhubJobScheduler jobScheduler;

    @Autowired
    public FinnhubJobWorker(RedisJobQueueService jobQueueService, ObjectMapper objectMapper, FinnhubJobScheduler jobScheduler) {
        this.jobQueueService = jobQueueService;
        this.objectMapper = objectMapper;
        this.jobScheduler = jobScheduler;
    }

//    @Scheduled(fixedRate = 3000)
    public String processJobs(){
        log.info("Entered Process Job");

        CompletableFuture<Void> runGetSymbolJob = CompletableFuture.supplyAsync( () -> {
            if(jobQueueService.totalJobsInQueue("symbol_job") == 0){
                jobScheduler.scheduledSymbolJob();
                log.info("Symbol Job Empty. Nothing To Run");
            }else if(jobQueueService.totalJobsInQueue("symbol_job") > 2){
                String symbolJob = jobQueueService.removeLastSymbolJobFromQueue().getUrl();

                log.info("Received URL FOR JOB IN JOBWORKER: {}" , symbolJob);
                SymbolLookup response = makeSymbolApiCall(symbolJob);
                log.info("Received Response in getSymbolJob. Response: {} ", response.getCount());
            }

            jobScheduler.scheduledSymbolJob();
            return null;
        });

        CompletableFuture<Void> runGetQuoteJob = CompletableFuture.supplyAsync( () -> {
            if(jobQueueService.totalJobsInQueue("quotes_job") == 0){
                jobScheduler.scheduledQuoteJob();
                log.info("Stock Quote Job Empty. Nothing To Run");
            }else if(jobQueueService.totalJobsInQueue("quotes_job") > 2){
                String stockQuoteJob = jobQueueService.removeLastSymbolJobFromQueue().getUrl();

                log.info("Received URL FOR JOB IN JOBWORKER: {}" , stockQuoteJob);
                StockQuotes response = makeStockQuotesApiCall(stockQuoteJob);
                log.info("Received Response in getQuotesJob. Response: {} ", response.getC());
            }

            jobScheduler.scheduledQuoteJob();
            return null;
        });

        CompletableFuture<Void> runCompanyNewsJob = CompletableFuture.supplyAsync( () -> {
            if(jobQueueService.totalJobsInQueue("company_news_job") == 0){
                jobScheduler.scheduledNewsJob();
                log.info("Symbol Job Empty. Nothing To Run");
            }else if(jobQueueService.totalJobsInQueue("company_news_job") > 2){
                String companyNewsJob = jobQueueService.removeLastSymbolJobFromQueue().getUrl();

                log.info("Received URL FOR JOB IN JOBWORKER: {}" , companyNewsJob);
                List<CurrentNews> response = makeCompanyNewsApiCall(companyNewsJob);
                log.info("Received Response in getCompanyNewsJob. Response: {} ", response.size());
            }

            jobScheduler.scheduledNewsJob();
            return null;
        });


       return  CompletableFuture.allOf(runGetSymbolJob, runGetQuoteJob, runCompanyNewsJob).join().toString();
    }

    private List<CurrentNews> makeCompanyNewsApiCall(String endpointURL){
        List<CurrentNews> currentNews;

        try{
            String response = apacheHttpCall.callApiViaUrl(endpointURL);
            currentNews = objectMapper.readValue(response, new TypeReference<>(){});

            log.info("Received News Lookup - Total Response Received: {}, Category In First Response: {} ",
                    currentNews.size(), currentNews.get(0).getCategory());
        }catch(Exception e){
            System.out.println("API Called Failed");
            throw new RuntimeException();
        }
        return currentNews;
    }

    private SymbolLookup makeSymbolApiCall(String endpointURL){

        SymbolLookup symbolLookUpResponse;

        try{
            String response = apacheHttpCall.callApiViaUrl(endpointURL);
            symbolLookUpResponse = objectMapper.readValue(response, SymbolLookup.class);

            log.info("Received Symbol Lookup - Total Response Received: {}, Symbol In First Response: {} ",
                    symbolLookUpResponse.getCount(), symbolLookUpResponse.getResult().get(0).getSymbol());
        }catch (Exception e){
            log.info("Call to symbol endpoint failed");
            throw new RuntimeException(e.getMessage());
        }

        return symbolLookUpResponse;
    }

    private StockQuotes makeStockQuotesApiCall(String endpointURL){

        StockQuotes stockQuotes;

        try{
            String response = apacheHttpCall.callApiViaUrl(endpointURL);
            stockQuotes = objectMapper.readValue(response, StockQuotes.class);

            log.info("Received Stock Lookup - Response Contains Value, Open: {} ", stockQuotes.getO());
        }catch(Exception e){
            System.out.println("Call to api endpoint failed");
            throw new RuntimeException();
        }

        return stockQuotes;
    }
}
