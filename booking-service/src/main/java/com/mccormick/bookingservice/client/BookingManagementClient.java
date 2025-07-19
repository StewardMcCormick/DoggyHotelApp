package com.mccormick.bookingservice.client;

import com.mccormick.bookingservice.entity.BookingInformation;

public interface BookingManagementClient {

	boolean isBookingPossible(BookingInformation bookingInformation);
}
