package com.mccormick.bookingservice.client;

import com.mccormick.bookingservice.entity.payload.BookingPayload;

public interface BookingManagementClient {

	boolean isBookingPossible(BookingPayload bookingPayload);

	BookingPayload createBooking(BookingPayload bookingPayload);
}
