package com.mccormick.bookingservice.entity;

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

	private List<Service> serviceList;

	private List<Cell> bookedCells;
}
