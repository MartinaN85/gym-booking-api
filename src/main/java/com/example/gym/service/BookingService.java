package com.example.gym.service;

import com.example.gym.dto.BookingDTO;
import com.example.gym.entity.Booking;
import com.example.gym.entity.Schedule;
import com.example.gym.entity.User;
import com.example.gym.exception.ConflictException;
import com.example.gym.exception.NotFoundException;
import com.example.gym.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserService userService;
    private final ScheduleService scheduleService;

    public BookingService(BookingRepository bookingRepository,
                          UserService userService,
                          ScheduleService scheduleService) {
        this.bookingRepository = bookingRepository;
        this.userService = userService;
        this.scheduleService = scheduleService;
    }

    public BookingDTO createBooking(BookingDTO dto) {

        Schedule schedule = scheduleService.findById(dto.scheduleId);
        User user = userService.findById(dto.userId);

        long bookedCount = bookingRepository.countByScheduleId(dto.scheduleId);
        if (bookedCount >= schedule.getActivity().getMaxParticipants()) {

            throw new ConflictException("Passet är fullt");
        }

        boolean alreadyBooked =
                bookingRepository.existsByUserIdAndScheduleId(dto.userId, dto.scheduleId);

        if (alreadyBooked) {
            throw new ConflictException("Du har redan bokat detta pass");
        }

        Booking b = new Booking();
        b.setBookingTime(LocalDateTime.now());
        b.setUser(user);
        b.setSchedule(schedule);

        return toDTO(bookingRepository.save(b));
    }

    public List<BookingDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public BookingDTO getBooking(Long id) {
        Booking b = bookingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Bokning hittades inte"));
        return toDTO(b);
    }

    public List<BookingDTO> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public BookingDTO updateBooking(Long id, BookingDTO dto) {

        Booking b = bookingRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Bokning hittades inte"));

        Schedule schedule = scheduleService.findById(dto.scheduleId);
        User user = userService.findById(dto.userId);

        long bookedCount = bookingRepository.countByScheduleId(dto.scheduleId);
        if (bookedCount >= schedule.getActivity().getMaxParticipants()) {

            throw new ConflictException("Passet är fullt");
        }

        boolean alreadyBooked =
                bookingRepository.existsByUserIdAndScheduleId(dto.userId, dto.scheduleId);

        if (alreadyBooked && !b.getUser().getId().equals(dto.userId)) {
            throw new ConflictException("Användaren har redan bokat detta pass");
        }

        b.setUser(user);
        b.setSchedule(schedule);

        return toDTO(bookingRepository.save(b));
    }

    public void deleteBooking(Long id) {
        if (!bookingRepository.existsById(id)) {
            throw new NotFoundException("Bokning hittades inte");
        }
        bookingRepository.deleteById(id);
    }

    private BookingDTO toDTO(Booking b) {
        BookingDTO dto = new BookingDTO();
        dto.setId(b.getId());
        dto.setBookingTime(b.getBookingTime());
        dto.setScheduleId(b.getSchedule().getId());
        dto.setUserId(b.getUser().getId());
        dto.setUserFirstName(b.getUser().getFirstName());
        dto.setUserLastName(b.getUser().getLastName());
        dto.setActivityName(b.getSchedule().getActivity().getActivityName());
        return dto;
    }
}
