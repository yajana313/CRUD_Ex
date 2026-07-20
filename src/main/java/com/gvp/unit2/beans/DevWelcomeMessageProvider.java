package com.gvp.unit2.beans;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/** 2.2 Profiles - only registered when spring.profiles.active includes "dev". */
@Component
@Profile("dev")
public class DevWelcomeMessageProvider implements WelcomeMessageProvider {

	@Override
	public String message() {
		return "Welcome, developer! You're on the DEV profile - mock data resets on every restart.";
	}
}
