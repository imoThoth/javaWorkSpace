package com.finance.microservices.service.scheduler;

import com.finance.microservices.models.generic.ApiJobModel;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Slf4j
@Service
public class FinnhubJobScheduler {

    @Value("${microservice.finnhub.apiKey}")
    private String FINNHUB_API_KEY;
    @Value("${microservice.finnhub.root.url}")
    private String FINNHUB_ROOT_URL;
    @Value("${microservice.finnhub.search}")
    private String FINNHUB_SEARCH_ENDPOINT;
    @Value("${microservice.finnhub.exchange}")
    private String FINNHUB_EXCHANGE_OPTION;
    @Value("${microservice.finnhub.token}")
    private String FINNHUB_TOKEN;
    @Value("${microservice.finnhub.quote}")
    private String FINNHUB_QUOTE_ENDPOINT;
    @Value("${microservice.finnhub.news}")
    private String FINNHUB_HISTORICAL_NEWS_ENDPOINT;

    /**
     *
     */
    private ArrayList<String> favouriteSymbolsQuery = new ArrayList<>();
    private ArrayList<String> favouriteQuotesQuery = new ArrayList<>();
    private ArrayList<String> favouriteNewssQuery = new ArrayList<>();

    @Autowired
    private RedisJobQueueService jobQueueService;

    /**
     * postConstruct makees sure that init will be the first to start
     * and ensure there are always items in the arrayList
     *
     * TODO: Change to a database call
     */
    @PostConstruct
    public void init(){
        favouriteNewssQuery.add("Technology"); favouriteNewssQuery.add("crypto"); favouriteNewssQuery.add("general");
        favouriteQuotesQuery.add("AAPL"); favouriteQuotesQuery.add("MSFT"); favouriteQuotesQuery.add("AMZN");
        favouriteSymbolsQuery.add("apple"); favouriteSymbolsQuery.add("amazon"); favouriteSymbolsQuery.add("google");

        scheduledNewsJob();
        scheduledQuoteJob();
        scheduledSymbolJob();
    }

    @Scheduled(fixedRate = 1000) //every minute
    public void scheduledSymbolJob(){

        boolean symbolJob = jobQueueService.isQueueEmpty("symbol_job");

        if(symbolJob){

            String stockSymbolUrl = FINNHUB_ROOT_URL + FINNHUB_SEARCH_ENDPOINT + favouriteSymbolsQuery.get(1)
                    + FINNHUB_EXCHANGE_OPTION + "US" + FINNHUB_TOKEN + FINNHUB_API_KEY;

//            String dummyURL = "https://finnhub.io/api/v1/search?q=apple&exchange=US&token=cks4gv9r01qstsqsq8ogcks4gv9r01qstsqsq8p0";

            log.info("Stock URL properties: {}", stockSymbolUrl);

            ApiJobModel generateNewJob = new ApiJobModel(stockSymbolUrl);
           jobQueueService.addJobForSymbolLookUp(generateNewJob);

           log.info("Created A New Job For Scheduled Symbol with ID: {}. Total Job in Queue: {} ",
                   generateNewJob.getId(), jobQueueService.totalJobsInQueue("symbol_job"));
        }
    }

    @Scheduled(fixedRate = 1000) //run every five second
    public void scheduledQuoteJob(){

        boolean quoteJobExist = jobQueueService.isQueueEmpty("quotes_job");

        if(quoteJobExist){
            log.info("No Jobs Available in scheduledSymbolJob, size is {} ", jobQueueService.isQueueEmpty("quotes_job"));

            String quoteJobUrl = FINNHUB_ROOT_URL + FINNHUB_QUOTE_ENDPOINT + favouriteQuotesQuery.get(1) + FINNHUB_TOKEN + FINNHUB_API_KEY;

            ApiJobModel generateNewJob = new ApiJobModel(quoteJobUrl);
            jobQueueService.addJobForQuoteLookUp(generateNewJob);

            log.info("Created A New Job For Scheduled News - ID: {} , Total Jobs in Queue: {}" ,generateNewJob.getId(),
                    jobQueueService.totalJobsInQueue("quotes_job"));
        }
    }


    @Scheduled(fixedRate = 1000)
//    @Scheduled(cron="0 0/5 * * * ?") //run every 5 minute
    public void scheduledNewsJob(){

        boolean newsJobExist = jobQueueService.isQueueEmpty("company_news_job");
        String fromDate = getMaxFromDate();
        String toDate = LocalDate.now().toString();

        if(newsJobExist){

            String newsSymbolUrl = FINNHUB_ROOT_URL + FINNHUB_HISTORICAL_NEWS_ENDPOINT + favouriteQuotesQuery.get(1) +
                    "&from=" + fromDate  + "&to=" + toDate + FINNHUB_TOKEN + FINNHUB_API_KEY;

            ApiJobModel generateNewJob = new ApiJobModel(newsSymbolUrl);
            jobQueueService.addJobForCompanyNewsLookUp(generateNewJob);

            log.info("Created A New Job For Scheduled News - ID: {} , Total Jobs in Queue: {}" ,generateNewJob.getId(),
                    jobQueueService.totalJobsInQueue("company_news_job"));
        }
    }

    private String getMaxFromDate() {
        LocalDate now = LocalDate.now();
        LocalDate lastYearsDate = now.minusMonths(11);

        return lastYearsDate.toString();
    }
}
