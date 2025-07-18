package com.mccormick.bookingmanagementservice;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class BookingManagementServiceApplication {

	@Value("${application.timezone:UTC}")
	private String timezone;

	public static void main(String[] args) {
		SpringApplication.run(BookingManagementServiceApplication.class, args);
	}

	@PostConstruct
	public void executeAfterMain() {
		TimeZone.setDefault(TimeZone.getTimeZone(timezone));
	}
}
