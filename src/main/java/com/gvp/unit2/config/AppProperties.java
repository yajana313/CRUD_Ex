package com.gvp.unit2.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 2.1 Configuration Classes / 2.2 Environment Properties.
 *
 * Type-safe binding of every "app.*" key in application*.properties, as an alternative
 * to sprinkling @Value("${app.foo}") everywhere. Registered via @EnableConfigurationProperties
 * on the main application class.
 */
@ConfigurationProperties(prefix = "app")
public class AppProperties {

	private String name;
	private String version;
	private String supportEmail;
	private String environmentMessage;
	private final Feature feature = new Feature();

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getSupportEmail() {
		return supportEmail;
	}

	public void setSupportEmail(String supportEmail) {
		this.supportEmail = supportEmail;
	}

	public String getEnvironmentMessage() {
		return environmentMessage;
	}

	public void setEnvironmentMessage(String environmentMessage) {
		this.environmentMessage = environmentMessage;
	}

	public Feature getFeature() {
		return feature;
	}

	public static class Feature {
		private boolean notificationsEnabled;
		private int maxBooksPerCategory;

		public boolean isNotificationsEnabled() {
			return notificationsEnabled;
		}

		public void setNotificationsEnabled(boolean notificationsEnabled) {
			this.notificationsEnabled = notificationsEnabled;
		}

		public int getMaxBooksPerCategory() {
			return maxBooksPerCategory;
		}

		public void setMaxBooksPerCategory(int maxBooksPerCategory) {
			this.maxBooksPerCategory = maxBooksPerCategory;
		}
	}
}
