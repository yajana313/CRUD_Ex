package com.gvp.unit2.beans;

import org.springframework.stereotype.Service;

@Service("email")
public class EmailNotificationService implements NotificationService {

	@Override
	public String send(String message) {
		return "Email sent: " + message;
	}
}
