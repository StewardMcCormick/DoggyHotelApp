package com.mccormick.bookingservice.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingInformation {

	private BookingType bookingType;

	private Integer duration;

	private List<Service> serviceList;

	private List<Cell> bookedCells;
}
