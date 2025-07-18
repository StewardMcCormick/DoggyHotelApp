package com.mccormick.bookingservice.entity;

import lombok.*;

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

	private Integer duration;

	private List<Service> serviceList;

	private List<Cell> bookedCells;
}
