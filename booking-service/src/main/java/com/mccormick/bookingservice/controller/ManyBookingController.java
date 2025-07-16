package com.mccormick.bookingservice.controller;

import com.mccormick.bookingservice.entity.Booking;
import com.mccormick.bookingservice.service.BookingService;
import com.mccormick.bookingservice.service.DefaultBookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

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
	public ResponseEntity<Booking> createBooking(@RequestBody Booking booking, UriComponentsBuilder uriBuilder) {
		Booking savedBooking = this.bookingService.create(booking);
		return ResponseEntity.created(uriBuilder.replacePath("/booking-api/v1/booking/{bookingId}")
						.build(savedBooking.getId()))
				.body(savedBooking);
	}

	@GetMapping("from-user/{userId}")
	public ResponseEntity<List<Booking>> findAllByTelegramUserChatId(@PathVariable("userId") Long id) {
		return ResponseEntity.ok(this.bookingService.findAllByTelegramUserChatId(id));
	}
}
