package com.mccormick.bookingmanagementservice.controller;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@ToString
@Getter
@Setter
public class ErrorResponse {

	private int status;

	private String message;
}
