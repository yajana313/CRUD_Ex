package com.gvp.unit2.beans;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

/**
 * 2.1 Bean Scopes - "request" gives one instance per HTTP request; every bean/controller
 * that gets it during the same request sees the same instance, but the next request gets a
 * fresh one. proxyMode = TARGET_CLASS lets this be injected straight into a singleton
 * controller: Spring injects a proxy that resolves to the real request-scoped instance
 * lazily, once an actual HTTP request is in flight.
 */
@Component
@Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
public class RequestScopedBean {

	private final int instanceHashCode = System.identityHashCode(this);

	public int getInstanceHashCode() {
		return instanceHashCode;
	}
}
