package com.gvp.unit2.beans;

import org.springframework.stereotype.Component;

/**
 * 2.1 Constructor Injection (recommended approach).
 *
 * Why preferred over field injection:
 *  - the field can be `final`, so the dependency is guaranteed non-null and immutable
 *    once the bean is built
 *  - the dependency is visible in the constructor signature - no hidden requirements
 *  - trivial to unit test: `new GreetingClientConstructor(new FakeGreetingService())`,
 *    no need to spin up a Spring context or use reflection-based mocking
 *  - @Autowired on the constructor is optional when there is only one constructor
 *    (Spring 4.3+ infers it automatically) - shown here explicitly for clarity.
 */
@Component
public class GreetingClientConstructor {

	private final GreetingService greetingService;

	public GreetingClientConstructor(GreetingService greetingService) {
		this.greetingService = greetingService;
	}

	public String greet(String name) {
		return "[constructor injection] " + greetingService.greet(name);
	}
}
