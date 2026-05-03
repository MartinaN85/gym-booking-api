package com.example.gym.dto;

public class ActivityDTO {

    public String activityName;
    public String activityDescription;
    public int durationMinutes;
    public int maxParticipants;

    public ActivityDTO(String activityName, String activityDescription, int durationMinutes, int maxParticipants) {
        this.activityName = activityName;
        this.activityDescription = activityDescription;
        this.durationMinutes = durationMinutes;
        this.maxParticipants = maxParticipants;
    }

    public ActivityDTO() {}

    public String getActivityName() {
        return activityName;
    }

    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }

    public String getActivityDescription() {
        return activityDescription;
    }

    public void setActivityDescription(String activityDescription) {
        this.activityDescription = activityDescription;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public int getMaxParticipants() {
        return maxParticipants;
    }

    public void setMaxParticipants(int maxParticipants) {
        this.maxParticipants = maxParticipants;
    }
}
