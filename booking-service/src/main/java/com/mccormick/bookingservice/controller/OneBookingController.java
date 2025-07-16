package com.mccormick.bookingservice.controller;

import com.mccormick.bookingservice.entity.Booking;
import com.mccormick.bookingservice.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.NoSuchElementException;

@RestController
@RequestMapping("booking-api/v1/booking/{id}")
public class OneBookingController {

	private final BookingService bookingService;

	@Autowired
	public OneBookingController(BookingService bookingService) {
		this.bookingService = bookingService;
	}

	@ModelAttribute("booking")
	public Booking getBooking(@PathVariable String id) {
		return this.bookingService.findById(id)
				.orElseThrow(() -> new NoSuchElementException("Booking not found"));
	}

	@GetMapping
	public ResponseEntity<Booking> findBooking(@ModelAttribute("booking") Booking booking) {
		return ResponseEntity.ok().body(booking);
	}

	@DeleteMapping
	public ResponseEntity<Void> deleteBooking(@PathVariable("id") String id) {
		this.bookingService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
