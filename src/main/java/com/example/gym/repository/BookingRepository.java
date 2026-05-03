package com.example.gym.repository;

import com.example.gym.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    long countByScheduleId(Long scheduleId);

    boolean existsByUserIdAndScheduleId(Long userId, Long scheduleId);
}
