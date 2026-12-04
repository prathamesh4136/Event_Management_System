package com.example.Event_Management_System.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "bookings",
       uniqueConstraints = @UniqueConstraint(
           columnNames = {"user_id", "event_id"}))
public class Booking {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne
	    @JoinColumn(name = "user_id")
	    private User user;

	    @ManyToOne
	    @JoinColumn(name = "event_id")
	    private Event event;

	    public Booking() {}

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public User getUser() {
	        return user;
	    }

	    public void setUser(User user) {
	        this.user = user;
	    }

	    public Event getEvent() {
	        return event;
	    }

	    public void setEvent(Event event) {
	        this.event = event;
	    }
	}
