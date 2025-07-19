package com.mccormick.bookingservice.client;

import lombok.RequiredArgsConstructor;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class BookingManagementRestClient implements BookingManagementClient {

	private final RestClient restClient;
}
