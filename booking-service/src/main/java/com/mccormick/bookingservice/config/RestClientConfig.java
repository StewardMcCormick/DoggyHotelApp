package com.mccormick.bookingservice.config;

import com.mccormick.bookingservice.client.BookingManagementRestClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

	@Bean
	public BookingManagementRestClient bookingManagementRestClient(
			@Value("${application.services.booking-management-service.base-url}") String bookingManagementBaseUrl
	) {
		return new BookingManagementRestClient(RestClient.builder()
				.baseUrl(bookingManagementBaseUrl)
				.build());
	}
}
