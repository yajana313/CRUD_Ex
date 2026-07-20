package com.gvp.unit2.runner;

import com.gvp.unit2.config.AppProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

/**
 * 2.2 Logging / Environment Properties - runs after {@link DataSeeder} (@Order(2) > @Order(1))
 * and prints a startup summary read from the Environment and from the bound AppProperties bean.
 */
@Component
@Order(2)
public class StartupInfoLogger implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(StartupInfoLogger.class);

	private final Environment environment;
	private final AppProperties appProperties;

	public StartupInfoLogger(Environment environment, AppProperties appProperties) {
		this.environment = environment;
		this.appProperties = appProperties;
	}

	@Override
	public void run(String... args) {
		log.info("=================================================================");
		log.info(" {} v{}", appProperties.getName(), appProperties.getVersion());
		log.info(" Active profile(s): {}", String.join(", ", environment.getActiveProfiles()));
		log.info(" Support email    : {}", appProperties.getSupportEmail());
		log.info(" Swagger UI       : http://localhost:{}/swagger-ui.html", environment.getProperty("server.port"));
		log.info("=================================================================");
	}
}
