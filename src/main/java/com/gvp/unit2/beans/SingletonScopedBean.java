package com.gvp.unit2.beans;

import org.springframework.stereotype.Component;

/**
 * 2.1 Bean Scopes - "singleton" is the default scope: exactly one instance per Spring
 * container, shared by every class that injects it. Every call to hashCode() below returns
 * the same value for the lifetime of the application.
 */
@Component
public class SingletonScopedBean {

	private final int instanceHashCode = System.identityHashCode(this);

	public int getInstanceHashCode() {
		return instanceHashCode;
	}
}
