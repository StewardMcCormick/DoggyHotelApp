package com.mccormick.bookingservice.entity;

public enum ServiceType {
	WALKING("walking"), DOG_NANNY("dogNanny"),
	CAT_SITTING("catSiting"), CAT_SITTING_WITH_GAME("catSittingWithGame"),
	RODENT_HOME_CARE("rodentHomeCare"), BIRD_HOME_CARE("birdHomeCare"),
	BATH_RENT("bathRent"), GROOMING("grooming"),
	ZOO_TAXI("zooTaxi");

	ServiceType(String serviceType) {
	}
}
