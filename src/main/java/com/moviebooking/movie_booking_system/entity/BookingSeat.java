package com.moviebooking.movie_booking_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class BookingSeat {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Booking booking;

    private String seatNumber;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}

	public String getSeatNumber() {
		return seatNumber;
	}

	public void setSeatNumber(String seatNumber) {
		this.seatNumber = seatNumber;
	}

	@Override
	public String toString() {
		return "BookingSeat [id=" + id + ", booking=" + booking + ", seatNumber=" + seatNumber + "]";
	}
    
    
}
