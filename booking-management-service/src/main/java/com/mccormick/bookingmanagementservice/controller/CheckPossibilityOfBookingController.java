package com.mccormick.bookingmanagementservice.controller;

import com.mccormick.bookingmanagementservice.model.Booking;
import com.mccormick.bookingmanagementservice.model.BookingInformation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("booking-management-api/is-booking-possible")
public class CheckPossibilityOfBookingController {

	@GetMapping
	public ResponseEntity<Boolean> checkIsBookingPossible(@RequestBody Booking booking) {
		return null;
	}
}
