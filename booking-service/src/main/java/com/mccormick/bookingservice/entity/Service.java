package com.mccormick.bookingservice.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Service {

	public enum ServiceType {
		WALKING, DOG_NANNY,
		CAT_SITTING, CAT_SITTING_WITH_GAME,
		RODENT_HOME_CARE, BIRD_HOME_CARE,
		BATH_RENT, GROOMING,
		ZOO_TAXI;
	}

	private ServiceType serviceType;

	private Integer numberOfNeededService;
}
