package com.learn.quartz.demo.controller;

import com.learn.quartz.demo.model.ScheduleModel;
import com.learn.quartz.demo.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.quartz.SchedulerException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/schedule")
@RequiredArgsConstructor
public class ScheduleController {

    private final ScheduleService scheduleService;

    @PostMapping("/create")
    public ResponseEntity<?> createSchedule(@RequestBody ScheduleModel model) throws SchedulerException {
        try{
            scheduleService.createJob(model);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Job scheduled successfully", "job", model.getCustId()));
    } catch (IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
    } catch (SchedulerException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", e.getMessage()));
    }
    }

}
