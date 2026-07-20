package com.gvp.unit2.beans;

import org.springframework.stereotype.Service;

@Service
public class GreetingServiceImpl implements GreetingService {

	@Override
	public String greet(String name) {
		return "Hello, " + name + "! Welcome to GVP Book Store.";
	}
}
