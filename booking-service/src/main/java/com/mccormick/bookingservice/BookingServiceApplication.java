package com.mccormick.bookingservice;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class BookingServiceApplication {

	@Value("${application.config.timezone:UTC}")
	private String timezone;

	public static void main(String[] args) {
		SpringApplication.run(BookingServiceApplication.class, args);
	}

	@PostConstruct
	public void executeAfterMain() {
		TimeZone.setDefault(TimeZone.getTimeZone(timezone));
	}
}
