package com.gvp.unit2.beans;

/** Two implementations exist below - @Qualifier picks between them at injection time. */
public interface NotificationService {

	String send(String message);
}
