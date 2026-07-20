package com.gvp.unit2.controller;

import com.gvp.unit2.beans.WelcomeMessageProvider;
import com.gvp.unit2.config.AppProperties;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 2.2 Spring Boot Development - Environment Properties &amp; Profiles.
 * Restart with `--spring.profiles.active=prod` (or set it in application.properties) and
 * hit this endpoint again: the message and log level both change.
 */
@RestController
@RequestMapping("/api/v1/demo/env")
@Tag(name = "Environment Demo", description = "Active profile, environment properties and @ConfigurationProperties")
public class EnvironmentController {

	private final Environment environment;
	private final AppProperties appProperties;
	private final WelcomeMessageProvider welcomeMessageProvider;

	@Value("${server.port}")
	private String serverPort;

	public EnvironmentController(Environment environment, AppProperties appProperties,
			WelcomeMessageProvider welcomeMessageProvider) {
		this.environment = environment;
		this.appProperties = appProperties;
		this.welcomeMessageProvider = welcomeMessageProvider;
	}

	@Operation(summary = "Show active profile, bound AppProperties and a profile-specific bean's message")
	@GetMapping
	public Map<String, Object> environmentInfo() {
		Map<String, Object> result = new LinkedHashMap<>();
		result.put("activeProfiles", environment.getActiveProfiles());
		result.put("serverPortViaValueAnnotation", serverPort);
		result.put("appName", appProperties.getName());
		result.put("appVersion", appProperties.getVersion());
		result.put("supportEmail", appProperties.getSupportEmail());
		result.put("notificationsEnabled", appProperties.getFeature().isNotificationsEnabled());
		result.put("maxBooksPerCategory", appProperties.getFeature().getMaxBooksPerCategory());
		result.put("profileSpecificWelcomeMessage", welcomeMessageProvider.message());
		return result;
	}
}
