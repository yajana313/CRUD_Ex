package com.gvp.unit2.config;

import com.gvp.unit2.beans.ResourcePoolBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 2.1 Configuration Classes - an alternative to @Component-scanned beans: here the bean
 * is defined explicitly with a @Bean factory method, and its lifecycle callbacks are wired
 * declaratively via initMethod/destroyMethod instead of annotations on the bean class itself.
 */
@Configuration
public class AppConfig {

	@Bean(initMethod = "init", destroyMethod = "cleanup")
	public ResourcePoolBean resourcePoolBean() {
		return new ResourcePoolBean();
	}
}
