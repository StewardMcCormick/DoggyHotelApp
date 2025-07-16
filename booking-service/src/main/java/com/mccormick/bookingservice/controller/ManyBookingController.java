package com.mccormick.bookingservice.controller;

import com.mccormick.bookingservice.entity.Booking;
import com.mccormick.bookingservice.service.BookingService;
import com.mccormick.bookingservice.service.DefaultBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("booking-api/v1/booking")
public class ManyBookingController {

	private final BookingService bookingService;

	@Autowired
	public ManyBookingController(DefaultBookingService bookingService) {
		this.bookingService = bookingService;
	}

	@PostMapping
	public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
		Booking savedBooking = this.bookingService.create(booking);
		return new ResponseEntity<>(savedBooking, HttpStatus.CREATED);
	}

	@GetMapping("from-user/{userId}")
	public ResponseEntity<List<Booking>> findAllByTelegramUserChatId(@PathVariable("userId") Long id) {
		return ResponseEntity.ok(this.bookingService.findAllByTelegramUserChatId(id));
	}
}
