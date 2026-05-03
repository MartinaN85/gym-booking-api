package com.example.gym.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ScheduleDTO {

    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private String activityName;

    public ScheduleDTO(LocalDate date, LocalTime startTime, LocalTime endTime, String activityName) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.activityName = activityName;
    }

    public ScheduleDTO() {}

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public String getActivityName() {
        return activityName;
    }

    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }
}
