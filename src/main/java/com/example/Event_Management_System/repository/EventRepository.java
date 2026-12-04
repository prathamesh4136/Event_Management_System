package com.example.Event_Management_System.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Event_Management_System.entity.*;

public interface EventRepository extends JpaRepository<Event, Long> {

}