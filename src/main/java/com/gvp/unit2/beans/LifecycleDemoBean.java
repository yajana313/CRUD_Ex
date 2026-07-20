package com.gvp.unit2.beans;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

/**
 * 2.1 Bean Lifecycle - shows every stage a singleton bean goes through, in the order Spring
 * actually calls them:
 *   constructor -> setters/@Autowired fields -> @PostConstruct -> InitializingBean.afterPropertiesSet()
 *   ... bean is ready and in use ...
 *   @PreDestroy -> DisposableBean.destroy() (on context shutdown)
 */
@Component
public class LifecycleDemoBean implements InitializingBean, DisposableBean {

	private static final Logger log = LoggerFactory.getLogger(LifecycleDemoBean.class);

	public LifecycleDemoBean() {
		log.info("[Lifecycle] 1. Constructor - dependencies not yet injected here");
	}

	@PostConstruct
	public void onPostConstruct() {
		log.info("[Lifecycle] 2. @PostConstruct - bean is constructed, safe to use injected dependencies");
	}

	@Override
	public void afterPropertiesSet() {
		log.info("[Lifecycle] 3. InitializingBean.afterPropertiesSet() - equivalent alternative to @PostConstruct");
	}

	@PreDestroy
	public void onPreDestroy() {
		log.info("[Lifecycle] 4. @PreDestroy - context is shutting down, release resources now");
	}

	@Override
	public void destroy() {
		log.info("[Lifecycle] 5. DisposableBean.destroy() - equivalent alternative to @PreDestroy");
	}
}
