package com.gvp.unit2.beans;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/**
 * 2.1 Bean Scopes - "prototype" gives a brand new instance every time it's requested from
 * the container (each getBean() call / each injection point via ObjectProvider). Contrast
 * with {@link SingletonScopedBean}: the hashCode here changes on every request.
 */
@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class PrototypeScopedBean {

	private final int instanceHashCode = System.identityHashCode(this);

	public int getInstanceHashCode() {
		return instanceHashCode;
	}
}
