package com.learn.quartz.demo.job;

import lombok.extern.slf4j.Slf4j;
import org.quartz.Job;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;

@Slf4j
public class SampleJob implements Job {
    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {

        JobDataMap dataMap= jobExecutionContext.getMergedJobDataMap();
        String custId= dataMap.getString("custId");
        String country= dataMap.getString("custCountry");
        String data= dataMap.getString("data");

        log.info("custId: {} country: {} data: {}",custId,country,data);
    }
}
