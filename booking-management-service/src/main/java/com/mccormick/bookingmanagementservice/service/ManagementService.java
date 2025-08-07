package com.mccormick.bookingmanagementservice.service;

import com.mccormick.bookingmanagementservice.model.Booking;
import com.mccormick.bookingmanagementservice.model.BookingInformation;

import java.util.Date;

public interface ManagementService {

	Booking addBookingInformation(Booking booking);

	void updateBookingInformation(Date now);
}
