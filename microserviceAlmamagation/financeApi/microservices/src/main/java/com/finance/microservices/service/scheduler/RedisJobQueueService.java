package com.finance.microservices.service.scheduler;

import com.finance.microservices.models.generic.ApiJobModel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class RedisJobQueueService {

    private static final String SYMBOL_LOOKUP_JOB_QUEUE = "symbol_job";
    private static final String QUOTES_LOOKUP_JOB_QUEUE = "quotes_job";
    private static final String COMPANY_NEWS_LOOKUP_JOB_QUEUE = "company_news_job";
    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * Adds Jobs to Queue
     * @param job
     */

    public void addJobForSymbolLookUp(ApiJobModel job){

        long currentJobs = totalJobsInQueue(SYMBOL_LOOKUP_JOB_QUEUE);
        log.info("RedisJobQueue addJobForSymbol, Total Jobs '{}'", totalJobsInQueue(SYMBOL_LOOKUP_JOB_QUEUE));

        redisTemplate.opsForList().rightPush(SYMBOL_LOOKUP_JOB_QUEUE, job);

        if(totalJobsInQueue(SYMBOL_LOOKUP_JOB_QUEUE) > currentJobs) {
            log.info("Added Job To For Symbol LookUp, Job Url: {}, Job ID: {}", job.getUrl(), job.getId());
        }else{
            log.info("Error Adding Job For Symbol LookUp, Job Url: {}, Job ID: {}", job.getUrl(), job.getId());
        }
    }

    public void addJobForQuoteLookUp(ApiJobModel job){
        redisTemplate.opsForList().rightPush(QUOTES_LOOKUP_JOB_QUEUE, job);
        log.info("Added Job To Queue, Job Url: {}, Job ID: {}" , job.getUrl(), job.getId());
    }

    public void addJobForCompanyNewsLookUp(ApiJobModel job){
        redisTemplate.opsForList().rightPush(COMPANY_NEWS_LOOKUP_JOB_QUEUE, job);
        log.info("Added Job To Queue, Job Url: {}, Job ID: {}" , job.getUrl(), job.getId());
    }

    /**
     * Get Job From Queue
     * Uses FIFO Approach
     * @return
     */

    public ApiJobModel removeLastSymbolJobFromQueue(){
        return (ApiJobModel) redisTemplate.opsForList().leftPop(SYMBOL_LOOKUP_JOB_QUEUE);
    }

    public ApiJobModel removeLastQuoteJobFromQueue(){
        return (ApiJobModel) redisTemplate.opsForList().leftPop(QUOTES_LOOKUP_JOB_QUEUE);
    }

    public ApiJobModel removeLastNewsJobFromQueue(){
        return (ApiJobModel) redisTemplate.opsForList().leftPop(COMPANY_NEWS_LOOKUP_JOB_QUEUE);
    }

    /**
     * Is Queue Empty
     */
    public boolean isQueueEmpty(String key){
        return redisTemplate.opsForList().size(key).intValue() == 0;
    }

    public long totalJobsInQueue(String key){
        if(redisTemplate.opsForList().size(key) != null){
            return redisTemplate.opsForList().size(key);
        }
        return 0L;
    }


}
