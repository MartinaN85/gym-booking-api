package com.example.gym.service;

import com.example.gym.dto.ActivityDTO;
import com.example.gym.entity.Activity;
import com.example.gym.exception.BadRequestException;
import com.example.gym.exception.NotFoundException;
import com.example.gym.repository.ActivityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityService {

    private final ActivityRepository activityRepository;

    public ActivityService(ActivityRepository activityRepository) {
        this.activityRepository = activityRepository;
    }

    public ActivityDTO createActivity(ActivityDTO dto) {
        Activity a = new Activity();
        a.setActivityName(dto.getActivityName());
        a.setActivityDescription(dto.getActivityDescription());
        a.setDurationMinutes(dto.getDurationMinutes());
        a.setMaxParticipants(dto.getMaxParticipants());
        Activity activity= activityRepository.save(a);

        return toDTO(activity);
    }

    private ActivityDTO toDTO(Activity activity) {
        ActivityDTO dto = new ActivityDTO();
        dto.setActivityName(activity.getActivityName());
        dto.setActivityDescription(activity.getActivityDescription());
        dto.setDurationMinutes(activity.getDurationMinutes());
        dto.setMaxParticipants(activity.getMaxParticipants());
        return dto;
    }


    public ActivityDTO getActivityById(Long id) {
        return toDTO(activityRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aktivitet hittades inte")));
    }

    public ActivityDTO updateActivity(Long id, ActivityDTO dto){
        Activity a = activityRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aktivitet hittades inte"));

        validateActivity(dto);

        a.setActivityName(dto.activityName);
        a.setActivityDescription(dto.activityDescription);
        a.setDurationMinutes(dto.durationMinutes);
        a.setMaxParticipants(dto.maxParticipants);

        return toDTO(activityRepository.save(a));
    }


    private void validateActivity(ActivityDTO dto) {
        if (dto.activityName == null || dto.activityName.isBlank()) {
            throw new BadRequestException("Aktivitetsnamn får inte vara tomt");
        }
        if (dto.maxParticipants <= 0) {
            throw new BadRequestException("Max antal deltagare måste vara större än 0");
        }
        if (dto.durationMinutes <= 0) {
            throw new BadRequestException("Duration måste vara större än 0");
        }
    }

    public void deleteActivity(Long id) {
        if (!activityRepository.existsById(id)) {
            throw new NotFoundException("Aktivitet hittades inte");
        }
        activityRepository.deleteById(id);
    }


    public Activity getActivityByName(String activityName) {
        Activity activity = activityRepository.findByActivityName(activityName);

        if (activity == null) {
            throw new NotFoundException("Aktivitet hittades inte");
        }

        return activity;
    }


    public List<ActivityDTO> getAllActivites() {
        return activityRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

}
