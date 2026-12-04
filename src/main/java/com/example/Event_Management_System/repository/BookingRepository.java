package com.example.Event_Management_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Event_Management_System.entity.*;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByEventId(Long eventId);

    boolean existsByUserIdAndEventId(Long userId, Long eventId);
}