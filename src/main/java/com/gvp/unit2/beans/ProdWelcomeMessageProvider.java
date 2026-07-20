package com.gvp.unit2.beans;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/** 2.2 Profiles - only registered when spring.profiles.active includes "prod". */
@Component
@Profile("prod")
public class ProdWelcomeMessageProvider implements WelcomeMessageProvider {

	@Override
	public String message() {
		return "Welcome to GVP Book Store. You're on the PROD profile - treat all data as production-sensitive.";
	}
}
