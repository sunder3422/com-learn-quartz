package com.learn.quartz.demo.model;

import lombok.Data;

@Data
public class ScheduleModel {

    String custId;
    String custCountry;
//    String timezone;
//    String frequency;
//    String day;
    String data;
//    String startTime;
//    String endTime;
    String cronExpression;
}
