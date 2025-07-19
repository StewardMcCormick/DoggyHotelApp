package com.mccormick.bookingmanagementservice.service;

import com.mccormick.bookingmanagementservice.model.BookingInformation;

import java.util.Date;

public interface ManagementService {

	boolean isBookingPossible(BookingInformation bookingInformation);

	void updateBookingInformation(Date now);
}
