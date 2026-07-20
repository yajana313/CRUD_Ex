package com.gvp.unit2;

import com.gvp.unit2.config.AppProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Entry point. @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan.
 * Auto-configuration is what wires up the embedded Tomcat server, Spring MVC's DispatcherServlet,
 * Jackson message converters, the validation starter, etc. just from the starters on the classpath.
 */
@SpringBootApplication
@EnableConfigurationProperties(AppProperties.class)
public class GvpSpringBootUnit2Application {

	public static void main(String[] args) {
		SpringApplication.run(GvpSpringBootUnit2Application.class, args);
	}
}
