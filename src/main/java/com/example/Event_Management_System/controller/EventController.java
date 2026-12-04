package com.example.Event_Management_System.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import com.example.Event_Management_System.entity.*;
import com.example.Event_Management_System.repository.*;

@Controller
public class EventController {

	@Autowired
    public EventRepository eventRepository;
	
	@Autowired
    public BookingRepository bookingRepository;

    public EventController(EventRepository eventRepository,
                           BookingRepository bookingRepository) {

        this.eventRepository = eventRepository;
        this.bookingRepository = bookingRepository;
    }

    @GetMapping("/events")
    public String viewEvents(HttpSession session, Model model) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null || !"USER".equals(user.getRole())) {
            return "redirect:/login";
        }

        model.addAttribute("events", eventRepository.findAll());

        return "events";
    }

    @PostMapping("/book/{id}")
    public String bookEvent(@PathVariable Long id,
                            HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        if (user == null || !"USER".equals(user.getRole())) {
            return "redirect:/login";
        }

        Event event = eventRepository.findById(id).orElse(null);

        if (event != null &&
            !bookingRepository.existsByUserIdAndEventId(user.getId(), id)) {

            Booking booking = new Booking();

            booking.setUser(user);
            booking.setEvent(event);

            bookingRepository.save(booking);
        }

        return "redirect:/events";
    }
}