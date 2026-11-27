package com.pccw.insight.is.util.request;

import com.fasterxml.jackson.core.type.TypeReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component("restRequestClientFactory")
public class RestRequestClientFactory implements BeanFactoryAware {
	private static final Logger LOGGER = LoggerFactory.getLogger(RestRequestClientFactory.class);

	private BeanFactory beanFactory;

	@SuppressWarnings("unchecked")
	protected <T> RestRequestClient<T> createClient() {
		return this.beanFactory.getBean(RestRequestClient.class);
	}

	@Override
	public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
		LOGGER.info("setting bean factory");
		if (this.beanFactory == null) {
			this.beanFactory = beanFactory;
		}
	}

	/*
	 * =================================
	 * Extend usage with userName
	 * =================================
	 */
	public <T> T post(String userName, String path, Object entity, TypeReference<T> typeRef) {
		return this.post(userName, path, entity, null, typeRef);
	}
	
	protected <T> T post(String userName, String path, Object entity, Map<String, Object> params, TypeReference<T> typeRef) {
		return this.<T> createClient().post(userName, path, entity, params, typeRef);
	}
	
	
	
	


	public <T> T get(String path) {
		return get("", path);
	}
	
	public <T> T get(String userName, String path) {
		return this.<T> createClient().get(userName, path, null, null);
	}
	
	public <T> T get(String path, TypeReference<T> typeRef) {
		return get("", path, typeRef);
	}
	
	public <T> T get(String userName, String path, TypeReference<T> typeRef) {
		return this.<T> createClient().get(userName, path, null, typeRef);
	}

	public <T> T get(String path, Map<String, Object> params, TypeReference<T> typeRef) {
		return get("", path, params, typeRef);
	}
	
	public <T> T get(String userName, String path, Map<String, Object> params, TypeReference<T> typeRef) {
		return this.<T> createClient().get(userName,path, params, typeRef);
	}

	public <T> T post(String path, Object entity, TypeReference<T> typeRef) {
		return this.post(path, entity, null, typeRef);
	}
	
	/*
	 * Should not expose both the entity and parameter map???
	 */
	protected <T> T post(String path, Object entity, Map<String, Object> params, TypeReference<T> typeRef) {
		return this.<T> createClient().post(path, entity, params, typeRef);
	}

	/*
	 * For PUT Request
	 */
	public <T> T put(String userName, String path, Object entity, TypeReference<T> typeRef) {
		return this.put(userName, path, entity, null, typeRef);
	}
	
	protected <T> T put(String userName, String path, Object entity, Map<String, Object> params, TypeReference<T> typeRef) {
		return this.<T> createClient().put(userName, path, entity, params, typeRef);
	}
	
}
