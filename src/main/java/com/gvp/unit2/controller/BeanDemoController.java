package com.gvp.unit2.controller;

import com.gvp.unit2.beans.GreetingClientConstructor;
import com.gvp.unit2.beans.GreetingClientField;
import com.gvp.unit2.beans.NotificationService;
import com.gvp.unit2.beans.PrototypeScopedBean;
import com.gvp.unit2.beans.RequestScopedBean;
import com.gvp.unit2.beans.SingletonScopedBean;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 2.1 Spring Core - live endpoints to observe IoC/DI/bean-scope behaviour instead of just
 * reading about it. Hit /scopes twice: the singleton hashcode never changes, the prototype
 * hashcode changes every call, and the request-scoped hashcode changes every HTTP request
 * but would stay the same across multiple beans within the *same* request.
 */
@RestController
@RequestMapping("/api/v1/demo/beans")
@Tag(name = "Spring Core Demo", description = "IoC/DI, bean scopes and qualifiers in action")
public class BeanDemoController {

	private final SingletonScopedBean singletonScopedBean;
	private final ObjectProvider<PrototypeScopedBean> prototypeScopedBeanProvider;
	private final RequestScopedBean requestScopedBean;
	private final GreetingClientConstructor greetingClientConstructor;
	private final GreetingClientField greetingClientField;
	private final Map<String, NotificationService> notificationServicesByQualifier;

	public BeanDemoController(SingletonScopedBean singletonScopedBean,
			ObjectProvider<PrototypeScopedBean> prototypeScopedBeanProvider,
			RequestScopedBean requestScopedBean,
			GreetingClientConstructor greetingClientConstructor,
			GreetingClientField greetingClientField,
			Map<String, NotificationService> notificationServicesByQualifier) {
		this.singletonScopedBean = singletonScopedBean;
		this.prototypeScopedBeanProvider = prototypeScopedBeanProvider;
		this.requestScopedBean = requestScopedBean;
		this.greetingClientConstructor = greetingClientConstructor;
		this.greetingClientField = greetingClientField;
		this.notificationServicesByQualifier = notificationServicesByQualifier;
	}

	@Operation(summary = "Compare singleton vs prototype vs request bean scopes - refresh twice to see the difference")
	@GetMapping("/scopes")
	public Map<String, Object> scopes() {
		Map<String, Object> result = new LinkedHashMap<>();
		result.put("singletonHashCode", singletonScopedBean.getInstanceHashCode());
		result.put("prototypeHashCode", prototypeScopedBeanProvider.getObject().getInstanceHashCode());
		result.put("requestScopedHashCode", requestScopedBean.getInstanceHashCode());
		result.put("note", "singletonHashCode never changes; prototypeHashCode changes on every call; "
				+ "requestScopedHashCode changes on every HTTP request but is stable within one request");
		return result;
	}

	@Operation(summary = "Constructor injection vs field injection - both work, constructor injection is preferred")
	@GetMapping("/greeting")
	public Map<String, String> greeting(@RequestParam(defaultValue = "Reader") String name) {
		Map<String, String> result = new LinkedHashMap<>();
		result.put("constructorInjection", greetingClientConstructor.greet(name));
		result.put("fieldInjection", greetingClientField.greet(name));
		return result;
	}

	@Operation(summary = "@Qualifier-style bean-name lookup when multiple implementations of an interface exist")
	@GetMapping("/notify")
	public String notify(@Parameter(description = "email or sms") @RequestParam String channel) {
		NotificationService service = notificationServicesByQualifier.get(channel);
		if (service == null) {
			return "Unknown channel '" + channel + "'. Valid values: " + notificationServicesByQualifier.keySet();
		}
		return service.send("Your order has shipped!");
	}
}
