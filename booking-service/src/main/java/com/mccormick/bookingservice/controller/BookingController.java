package com.mccormick.bookingservice.controller;

import com.mccormick.bookingservice.entity.Booking;
import com.mccormick.bookingservice.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("booking-api/v1/bookings")
public class BookingController {

	private final BookingService bookingService;

	@Autowired
	public BookingController(BookingService bookingService) {
		this.bookingService = bookingService;
	}

	@PostMapping
	public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
		bookingService.save(booking);
		return new ResponseEntity<>(booking, HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public ResponseEntity<List<Booking>> findAllByTelegramUserChatId(@PathVariable Long id) {
		return ResponseEntity.ok(bookingService.findAllByTelegramUserChatId(id));
	}
}
