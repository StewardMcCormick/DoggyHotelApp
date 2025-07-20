package com.mccormick.bookingservice.entity.payload;

import com.mccormick.bookingservice.entity.BookingInformation;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookingPayload {

	private String id;

	private BookingInformationPayload bookingInformation;
}
