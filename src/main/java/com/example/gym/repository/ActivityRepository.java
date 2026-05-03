package com.example.gym.repository;

import com.example.gym.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepository extends JpaRepository<Activity, Long> {

    Activity findByActivityName(String activityName);
}
