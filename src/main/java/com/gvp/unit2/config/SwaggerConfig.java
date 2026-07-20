package com.gvp.unit2.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 2.1 Configuration Classes - a @Configuration class whose only job is to publish beans
 * (here: OpenAPI metadata) into the application context, picked up by springdoc to render
 * Swagger UI at /swagger-ui.html.
 */
@Configuration
public class SwaggerConfig {

	@Bean
	public OpenAPI gvpOpenAPI() {
		return new OpenAPI()
				.info(new Info()
						.title("GVP Book Store API")
						.description("Unit 2 demo: Spring Core, Spring Boot and Spring MVC concepts, "
								+ "backed by in-memory mock data (no database).")
						.version("1.0.0")
						.contact(new Contact().name("GVP").email("support@gvpbookstore.com")));
	}
}
