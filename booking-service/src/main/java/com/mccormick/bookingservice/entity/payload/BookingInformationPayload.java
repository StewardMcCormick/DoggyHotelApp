package com.mccormick.bookingservice.entity.payload;

import com.mccormick.bookingservice.entity.Cell;
import lombok.*;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BookingInformationPayload {

	public enum BookingTypePayload {
		DAILY,
		HOURLY,
	}

	private BookingTypePayload bookingType;

	private Date startBookingDate;

	private Date endBookingDate;

	private List<Cell> bookedCells;
}
