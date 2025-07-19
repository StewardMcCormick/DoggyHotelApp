package com.mccormick.bookingmanagementservice.model;

import lombok.*;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BookingInformation {

	public enum BookingType {
		DAILY,
		HOURLY,
	}

	private BookingType bookingType;

	private Date startBookingDate;

	private Date endBookingDate;

	private List<Cell> bookedCells;
}
