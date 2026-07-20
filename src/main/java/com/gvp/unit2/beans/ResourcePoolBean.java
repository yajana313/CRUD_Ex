package com.gvp.unit2.beans;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 2.1 Bean Lifecycle - a plain class with no Spring annotations at all. Its init()/cleanup()
 * are wired as lifecycle callbacks purely through @Bean(initMethod=, destroyMethod=) in
 * {@link com.gvp.unit2.config.AppConfig}. Useful when you don't own the class (e.g. a
 * third-party library) so you can't add @PostConstruct/@PreDestroy to it directly.
 */
public class ResourcePoolBean {

	private static final Logger log = LoggerFactory.getLogger(ResourcePoolBean.class);
	private boolean open;

	public void init() {
		open = true;
		log.info("[Lifecycle] ResourcePoolBean.init() called by container (via @Bean initMethod)");
	}

	public void cleanup() {
		open = false;
		log.info("[Lifecycle] ResourcePoolBean.cleanup() called by container (via @Bean destroyMethod)");
	}

	public boolean isOpen() {
		return open;
	}
}
