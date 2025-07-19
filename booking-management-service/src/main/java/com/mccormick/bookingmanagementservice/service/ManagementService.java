package com.mccormick.bookingmanagementservice.service;

import com.mccormick.bookingmanagementservice.model.BookingInformation;

public interface ManagementService {

	boolean isBookingPossible(BookingInformation bookingInformation);
}
