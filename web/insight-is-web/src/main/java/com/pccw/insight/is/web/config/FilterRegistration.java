package com.pccw.insight.is.web.config;

import com.pccw.insight2.web.filter.CustomAuthenticationFilter;
import com.pccw.insight2.web.filter.CustomCas20ProxyReceivingTicketValidationFilter;
import com.pccw.insight2.web.filter.JWTokenFilter;
import com.pccw.insight.is.web.filter.StaticResourceFilter;
import com.pccw.insight.is.web.filter.NoHashRedirectFilter;
import org.jasig.cas.client.util.AssertionThreadLocalFilter;
import org.jasig.cas.client.util.HttpServletRequestWrapperFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import javax.servlet.DispatcherType;

@Component
public class FilterRegistration {

  @Value("${filterEnable}")
  private String filterEnable;

  @Value("${filterUrlPattern}")
  private String filterUrlPattern;

  @Value("${serverName}")
  private String serverName;

  @Value("${casServer}")
  private String casServer;

  @Value("${casServerLoginUrl}")
  private String casServerLoginUrl;

  @Value("${apiServer}")
  private String currentUserServer;

  @Value("${currentUserServiceUrl}")
  private String currentUserServiceUrl;

  @Value("${currentUserServiceToken}")
  private String currentUserServiceToken;

  @Value("${jwtoken}")
  private String jwtoken;

  @Value("${healthCheckPath}")
  private String healthCheckPath;

  @Value("${authorizeServicePath:/pccw-insight-security-rest/app/common/user/authorize}")
  private String authorizeServicePath;

  @Bean
  public FilterRegistrationBean<StaticResourceFilter> staticResourceFilterRegistration() {
    FilterRegistrationBean<StaticResourceFilter> registration = new FilterRegistrationBean<StaticResourceFilter>();
    registration.setFilter(new StaticResourceFilter());
    registration.addUrlPatterns(filterUrlPattern);
    registration.setName("Static Resource Filter");
    registration.setEnabled(true);
    registration.setDispatcherTypes(DispatcherType.REQUEST);
    if(filterEnable.equalsIgnoreCase("false")){
      registration.setEnabled(false);
    }
    registration.setOrder(0);
    return registration;
  }
  @Bean
  public FilterRegistrationBean<JWTokenFilter> jwtokenFilterRegistration() {
    FilterRegistrationBean<JWTokenFilter> registration = new FilterRegistrationBean<JWTokenFilter>();
    registration.setFilter(new com.pccw.insight2.web.filter.JWTokenFilter());
    registration.addInitParameter("ISSUER", "PCCW Global");
    registration.addInitParameter("AUDIENCE", "PCCW Global");
    registration.addInitParameter("TOKEN_EXPIRY_MINUTES", "1");
    registration.addInitParameter("TOKEN_VALIDITY_MINUTES", "1");
    registration.addInitParameter("NOT_BEFORE_MINUTES", "2");
    registration.addInitParameter("SUBJECT", "Subject");
    registration.addInitParameter("CONCURRENT_URL", "concurrent");
    registration.addInitParameter("LOGOUT_URL", "logout.jsp");
    registration.addInitParameter("JSON_WEB_KEY", jwtoken);
    registration.addUrlPatterns(filterUrlPattern);
    registration.setName("JWT Filter");
    registration.setEnabled(true);
    registration.setDispatcherTypes(DispatcherType.REQUEST);
    if(filterEnable.equalsIgnoreCase("false")){
      registration.setEnabled(false);
    }
    registration.setOrder(1);
    return registration;
  }
  @Bean
  public FilterRegistrationBean<CustomAuthenticationFilter> customAuthenticationFilterRegistration() {
    FilterRegistrationBean<CustomAuthenticationFilter> registration = new FilterRegistrationBean<CustomAuthenticationFilter>();
    registration.setFilter(new com.pccw.insight2.web.filter.CustomAuthenticationFilter());
    registration.addInitParameter("casServerLoginUrl", casServer+casServerLoginUrl);
    registration.addInitParameter("serverName", serverName);
    registration.addUrlPatterns(filterUrlPattern);
    registration.setName("CAS Authentication Filter");
    registration.setEnabled(true);
    if(filterEnable.equalsIgnoreCase("false")){
      registration.setEnabled(false);
    }
    registration.setDispatcherTypes(DispatcherType.REQUEST);
    registration.setOrder(2);
    return registration;
  }

  @Bean
  public FilterRegistrationBean<CustomCas20ProxyReceivingTicketValidationFilter> customCas20ProxyReceivingTicketValidationFilterRegistration() {
    FilterRegistrationBean<CustomCas20ProxyReceivingTicketValidationFilter> registration = new FilterRegistrationBean<CustomCas20ProxyReceivingTicketValidationFilter>();
    registration.setFilter(new com.pccw.insight2.web.filter.CustomCas20ProxyReceivingTicketValidationFilter());
    registration.addInitParameter("casServerUrlPrefix", casServer);
    registration.addInitParameter("serverName", serverName);
    registration.addInitParameter("redirectAfterValidation", "false");
    registration.addInitParameter("tolerance", "120000");
    registration.addInitParameter("CURRENT_USER_WS_URL", currentUserServer+currentUserServiceUrl);
    registration.addInitParameter("CURRENT_USER_WS_OAUTH_TOKEN", currentUserServiceToken);
    registration.addUrlPatterns(filterUrlPattern);
    registration.setName("CAS Validation Filter");
    registration.setEnabled(true);
    if(filterEnable.equalsIgnoreCase("false")){
      registration.setEnabled(false);
    }
    registration.setDispatcherTypes(DispatcherType.REQUEST);
    registration.setOrder(3);
    return registration;
  }

  @Bean
  public FilterRegistrationBean<HttpServletRequestWrapperFilter> httpServletRequestWrapperFilterRegistration() {
    FilterRegistrationBean<HttpServletRequestWrapperFilter> registration = new FilterRegistrationBean<HttpServletRequestWrapperFilter>();
    registration.setFilter(new org.jasig.cas.client.util.HttpServletRequestWrapperFilter());
    registration.addUrlPatterns(filterUrlPattern);
    registration.setName("CAS HttpServletRequest Wrapper Filter");
    registration.setEnabled(true);
    if(filterEnable.equalsIgnoreCase("false")){
      registration.setEnabled(false);
    }
    registration.setDispatcherTypes(DispatcherType.REQUEST);
    registration.setOrder(4);
    return registration;
  }

  @Bean
  public FilterRegistrationBean<AssertionThreadLocalFilter> assertionThreadLocalFilterRegistration() {
    FilterRegistrationBean<AssertionThreadLocalFilter> registration = new FilterRegistrationBean<AssertionThreadLocalFilter>();
    registration.setFilter(new org.jasig.cas.client.util.AssertionThreadLocalFilter());
    registration.addUrlPatterns(filterUrlPattern);
    registration.setName("CAS Assertion Thread Local Filter");
    registration.setEnabled(true);
    if(filterEnable.equalsIgnoreCase("false")){
      registration.setEnabled(false);
    }
    registration.setDispatcherTypes(DispatcherType.REQUEST);
    registration.setOrder(5);
    return registration;
  }

}
