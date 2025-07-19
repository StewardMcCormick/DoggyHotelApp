package com.mccormick.bookingservice.client;

import com.mccormick.bookingservice.entity.Booking;

public interface BookingManagementClient {

	boolean isBookingPossible(Booking booking);
}
