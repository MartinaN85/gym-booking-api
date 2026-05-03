package com.example.gym.service;

import com.example.gym.dto.ScheduleDTO;
import com.example.gym.entity.Activity;
import com.example.gym.entity.Schedule;
import com.example.gym.exception.BadRequestException;
import com.example.gym.exception.NotFoundException;
import com.example.gym.repository.ScheduleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final ActivityService activityService;

    public ScheduleService(ScheduleRepository scheduleRepository, ActivityService activityService) {
        this.scheduleRepository = scheduleRepository;
        this.activityService = activityService;
    }

    public ScheduleDTO createSchedule(ScheduleDTO dto) {
        Activity activity = activityService.getActivityByName(dto.getActivityName());

        Schedule s = new Schedule();
        s.setActivity(activity);
        s.setDate(dto.getDate());
        s.setStartTime(dto.getStartTime());
        s.setEndTime(dto.getEndTime());
        Schedule schedule = scheduleRepository.save(s);

        return toDTO(schedule);
    }

    public ScheduleDTO toDTO(Schedule s) {
        ScheduleDTO dto = new ScheduleDTO();
        dto.setActivityName(s.getActivity().getActivityName());
        dto.setDate(s.getDate());
        dto.setStartTime(s.getStartTime());
        dto.setEndTime(s.getEndTime());
        return dto;
    }

    public List<ScheduleDTO> getAllSchedules() {
        return scheduleRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public ScheduleDTO getScheduleById(Long id) {
        return toDTO(scheduleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Schema hittades inte")));
    }

    public ScheduleDTO updateSchedule(Long id, ScheduleDTO dto) {
        Schedule s = scheduleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Schema hittades inte"));

        validateSchedule(dto);

        Activity activity = activityService.getActivityByName(dto.getActivityName());

        s.setActivity(activity);
        s.setDate(dto.getDate());
        s.setStartTime(dto.getStartTime());
        s.setEndTime(dto.getEndTime());

        return toDTO(scheduleRepository.save(s));
    }

    public void validateSchedule(ScheduleDTO dto) {
        if (dto.getActivityName()== null) {
            throw new BadRequestException("activityName får inte vara null");
        }
        if (dto.getDate() == null) {
            throw new BadRequestException("Datum får inte vara tomt");
        }
        if (dto.getStartTime() == null || dto.getEndTime() == null) {
            throw new BadRequestException("Start- och sluttid måste anges");
        }
        if (dto.getEndTime().isBefore(dto.getStartTime())) {
            throw new BadRequestException("Sluttid kan inte vara före starttid");
        }
    }

    public void deleteSchedule(Long id) {
        if (!scheduleRepository.existsById(id)) {
            throw new NotFoundException("Schema hittades inte");
        }
        scheduleRepository.deleteById(id);
    }

    public Schedule findById(Long id) {
        return scheduleRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Schema hittades inte"));
    }
}
