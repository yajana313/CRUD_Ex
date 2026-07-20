package com.gvp.unit2.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 2.1 Field Injection - kept only for side-by-side comparison with
 * {@link GreetingClientConstructor}. Works, but generally discouraged because:
 *  - the field can't be final, so it's mutable after construction
 *  - the dependency is invisible from outside the class (no constructor signature to read)
 *  - unit testing requires either a Spring context or reflection to set the field
 *  - it's easy to end up with too many dependencies without noticing, since there's no
 *    constructor parameter list growing longer to warn you
 */
@Component
public class GreetingClientField {

	@Autowired
	private GreetingService greetingService;

	public String greet(String name) {
		return "[field injection] " + greetingService.greet(name);
	}
}
