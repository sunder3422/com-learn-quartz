package com.learn.quartz.demo.service;

import com.learn.quartz.demo.job.SampleJob;
import com.learn.quartz.demo.model.ScheduleModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.quartz.*;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ScheduleService {

    private final Scheduler scheduler;

    public void createJob(ScheduleModel request) throws SchedulerException {
        JobKey jobKey= new JobKey(request.getCustId(),request.getCustCountry());

        //if job alreay exist throw exception
        if(scheduler.checkExists(jobKey)){
            throw new IllegalStateException("Job already exit: "+jobKey);
        }

        JobDataMap jobDataMap= new JobDataMap();
        Map<String,String> data= new HashMap<>();
        data.put("custId",request.getCustId());
        data.put("custCountry",request.getCustCountry());
        data.put("data",request.getData());
        jobDataMap.putAll(data);

        //build the job detail
        JobDetail jobDetail= JobBuilder.newJob(SampleJob.class)
                .withIdentity(jobKey)
                .usingJobData(jobDataMap)
                .storeDurably()
                .build();

        Trigger trigger= TriggerBuilder.newTrigger()
                .withIdentity(request.getCustId()+"-trigger"+request.getCustCountry())
                .forJob(jobDetail)
                .withSchedule(CronScheduleBuilder.cronSchedule(request.getCronExpression())
                        .withMisfireHandlingInstructionFireAndProceed())
                .build();

        scheduler.scheduleJob(jobDetail,trigger);
        log.info("Scheduled job {} with cron {}",jobKey,request.getCronExpression());
    }
}
