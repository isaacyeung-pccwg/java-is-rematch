package com.pccw.insight.is.ws.configuration;

import com.pccw.insight.is.ws.filter.RequestFilter;
import com.pccw.insight.is.ws.service.AuthorizationService;
import com.pccw.insight.is.ws.util.JwtValidator;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import javax.servlet.DispatcherType;

@Component
public class FilterRegistration {

	@Bean
	public FilterRegistrationBean<RequestFilter> requestFilterRegistration(JwtValidator jwtValidator, AuthorizationService authorizationService) {
		FilterRegistrationBean<RequestFilter> registration = new FilterRegistrationBean<>();
		//registration.setFilter(new RequestFilter(issuer, audience));
		registration.setFilter(new RequestFilter(jwtValidator, authorizationService));
		registration.setName("Request Check Filter");
		registration.setEnabled(true);
		registration.setDispatcherTypes(DispatcherType.REQUEST);
		registration.setOrder(0);
		return registration;
	}	

}
