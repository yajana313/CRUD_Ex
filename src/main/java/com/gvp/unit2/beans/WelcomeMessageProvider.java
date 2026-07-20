package com.gvp.unit2.beans;

/** Two implementations exist below, each active only for one Spring profile (@Profile). */
public interface WelcomeMessageProvider {

	String message();
}
