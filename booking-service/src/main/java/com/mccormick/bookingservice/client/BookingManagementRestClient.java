package com.mccormick.bookingservice.client;

import com.mccormick.bookingservice.entity.payload.BookingPayload;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClient;

@RequiredArgsConstructor
public class BookingManagementRestClient implements BookingManagementClient {

	private final RestClient restClient;

	@Override
	public BookingPayload createBooking(BookingPayload bookingPayload) {
		ResponseEntity<BookingPayload> apiResponse = restClient.post()
				.uri("/booking-management-api/v1/")
				.accept(MediaType.APPLICATION_JSON)
				.body(bookingPayload)
				.retrieve()
				.onStatus(HttpStatusCode::is4xxClientError, ((request, response) -> {
					throw new ResourceAccessCustomException(
							response.getStatusCode() + response.getStatusText() + "on request: "  + request
					);
				}))
				.toEntity(BookingPayload.class);

		return apiResponse.getBody();
	}

	@Override
	public boolean isBookingPossible(BookingPayload bookingPayload) {
		return Boolean.TRUE.equals(restClient.get()
				.uri("/booking-management-api/is-booking-possible")
				.accept(MediaType.APPLICATION_JSON)
				.retrieve()
						.onStatus(HttpStatusCode::is4xxClientError,
								(request, response) -> {
									throw new ResourceAccessCustomException(
											response.getStatusCode() + response.getStatusText() + "on request: "  + request
									);
								})
				.body(Boolean.class));
	}
}
