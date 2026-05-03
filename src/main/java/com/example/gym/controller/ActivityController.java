package com.example.gym.controller;

import com.example.gym.dto.ActivityDTO;
import com.example.gym.service.ActivityService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activities")
public class ActivityController {

    private final ActivityService activityService;

    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @PostMapping
    public ActivityDTO createActivity(@RequestBody ActivityDTO dto) {
        return activityService.createActivity(dto);
    }


    @GetMapping
    public List<ActivityDTO> getAllActivities() {

        return activityService.getAllActivites();
    }

    @GetMapping("/{id}")
    public ActivityDTO getActivity(@PathVariable Long id) {

        return activityService.getActivityById(id);
    }

    @PutMapping("/{id}")
    public ActivityDTO updateActivity(@PathVariable Long id, @RequestBody ActivityDTO dto) {
        return activityService.updateActivity(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteActivity(@PathVariable Long id) {

        activityService.deleteActivity(id);
    }
}



