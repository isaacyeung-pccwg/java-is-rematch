package com.pccw.insight.is.ws.filter;

import com.pccw.insight.is.ws.util.JwtValidator;
import com.pccw.insight.is.ws.service.AuthorizationService;
import com.auth0.jwt.JWT;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.interfaces.DecodedJWT;
import com.auth0.jwt.interfaces.Claim;
import com.auth0.jwk.JwkProvider;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.JWTVerifier;

import java.io.IOException;
import java.security.InvalidParameterException;
import java.security.interfaces.RSAPublicKey;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.json.simple.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.HttpClientErrorException;
//import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.Enumeration;

@Component
public class RequestFilter implements Filter {
	
	private final Logger logger = LoggerFactory.getLogger(RequestFilter.class);
	
	final JwtValidator jwtValidator;
	final AuthorizationService authorizationService;	
	
	public RequestFilter(JwtValidator jwtValidator, AuthorizationService authorizationService) {
		this.jwtValidator = jwtValidator;
		this.authorizationService = authorizationService;
	}

	@Override
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
		HttpServletRequest request = (HttpServletRequest) servletRequest;
		HttpServletResponse response = (HttpServletResponse) servletResponse;
		//RequestWrapper resWrapper = new RequestWrapper(response);
		RequestWrapper reqWrapper = new RequestWrapper(request);

//		String url = request.getRequestURI();
		String url = request.getServletPath();
		String method = request.getMethod();
		String authorization = request.getHeader("authorization");

		String token = extractJWT(request);
		String username = null;
				
		if ( token != null ) {
			//DecodedJWT jwt = jwtValidator.validate(token);
			logger.debug("IS-rematch authorization come from TYK");
			try {
				username = authorizationService.isAuthorized(method, url, token);
			} catch (HttpClientErrorException.Unauthorized ex ) {
				logger.error("Unauthorized! Status: {}, Body: {} (url: {}, method: {})", ex.getStatusCode(), ex.getResponseBodyAsString(), url, method);
				response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "USER IS NOT AUTHORIZATION TO CALl THE API");
				return;
			} catch (Exception e) {
				logger.error("IS-rematch Authorization Error : {} (url: {}, method: {})", e.getMessage(), url, method);
				response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Authorization service error");
				return;
			}
			reqWrapper.putHeader("username", username);
			filterChain.doFilter(reqWrapper, servletResponse);			

		} else {
			logger.debug("IS-rematch authorization come from WSO2");
			filterChain.doFilter(servletRequest, servletResponse);
		}

	}

	public String extractJWT(HttpServletRequest request) {
		String bearerToken = request.getHeader(HttpHeaders.AUTHORIZATION);
//		logger.debug("bearerToken: [" + bearerToken + "]");
		if (StringUtils.isNotBlank(bearerToken) && StringUtils.startsWith(bearerToken,"Bearer")) {
			return bearerToken.substring(7);
		}
		return null;
	}
	
}
