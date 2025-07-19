package com.mccormick.bookingmanagementservice.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Booking {

	private String id;

	private BookingInformation bookingInformation;
}
