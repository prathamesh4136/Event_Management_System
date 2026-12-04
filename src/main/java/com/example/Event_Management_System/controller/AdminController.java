
package com.example.Event_Management_System.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import com.example.Event_Management_System.entity.*;
import com.example.Event_Management_System.repository.*;

import java.time.LocalDate;

@Controller
public class AdminController {

	@Autowired
    private final EventRepository eventRepository;
	
	@Autowired
    private final BookingRepository bookingRepository;

    public AdminController(EventRepository eventRepository,
                           BookingRepository bookingRepository) {

        this.eventRepository = eventRepository;
        this.bookingRepository = bookingRepository;
    }

    // Check Admin Login
    private boolean isAdmin(HttpSession session) {

        User user = (User) session.getAttribute("loggedUser");

        return user != null && "ADMIN".equals(user.getRole());
    }

    // View All Events
    @GetMapping("/admin/events")
    public String adminEvents(HttpSession session, Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        model.addAttribute("events", eventRepository.findAll());

        return "admin-events";
    }

    // Open Create Event Page
    @GetMapping("/admin/create-event")
    public String createEventPage(HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        return "create-event";
    }

    // Create New Event
    @PostMapping("/admin/create-event")
    public String createEvent(
            @RequestParam String eventName,
            @RequestParam String eventDate,
            @RequestParam String location,
            @RequestParam String details,
            HttpSession session) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        Event event = new Event();

        event.setEventName(eventName);
        event.setEventDate(LocalDate.parse(eventDate));
        event.setLocation(location);
        event.setDetails(details);

        eventRepository.save(event);

        return "redirect:/admin/events";
    }

    // View Users
    @GetMapping("/admin/event-users/{id}")
    public String viewRegisteredUsers(
            @PathVariable Long id,
            HttpSession session,
            Model model) {

        if (!isAdmin(session)) {
            return "redirect:/login";
        }

        Event event = eventRepository.findById(id).orElse(null);

        if (event == null) {
            return "redirect:/admin/events";
        }

        model.addAttribute("events", eventRepository.findAll());
        model.addAttribute("event", event);

        model.addAttribute(
                "bookings",
                bookingRepository.findByEventId(id));

        return "admin-events";
    }

    
    }

