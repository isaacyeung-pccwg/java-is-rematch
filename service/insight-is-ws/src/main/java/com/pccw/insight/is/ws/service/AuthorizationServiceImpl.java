package com.pccw.insight.is.ws.service;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.MultiValueMap;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.http.ResponseEntity;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import com.pccw.insight.is.ws.client.TykRestClient;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class AuthorizationServiceImpl implements AuthorizationService {

	public static final String CACHE_KEY = "isAuthorized";

	private final Logger logger = LoggerFactory.getLogger(this.getClass());	

	private TykRestClient tykRestClient = null;

	@Value("${tyk.base-url}")
	private String tykeBaseUri;  

	@Value("${tyk.app.is-rematch.oauth-token-uri}")
	private String tokenURL;
  
	@Value("${tyk.app.is-rematch.client-id}")
	private String clientId;

	@Value("${tyk.app.is-rematch.client-secret}")
	private String clientSecret;

	@Value("${tyk.app.is-rematch.audience}")
	private String audience ;

	@Value("${tyk.app.bond-common.authorization-api}")
	private String authAPI;

	@Value("${basePath}")
	private String basePath;

	@Override
	public String isAuthorized(String method, String uri, String token) throws Exception {
		logger.debug("AuthorizationServiceImpl :: isAuthorized -- method = {}, uri = {}, token = {}", method, uri, token);

		if ( tykRestClient == null ) {
			this.tykRestClient = new TykRestClient(tykeBaseUri, tokenURL, clientId, clientSecret, audience);
		}
		
		JSONObject bodyJson = new JSONObject();
		bodyJson.put("method", method);
		uri = basePath + uri;
		bodyJson.put("uri", uri);

		logger.debug("Body Json : {}", bodyJson.toString().replace("\\/", "/"));
		
		Map<String, String> uriVariables = new HashMap<>();
		MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
		params.add("requireUsername", "Y");
		//Map<String, String> extraHeaders = new HashMap<>();
		//extraHeaders.put("authorization_key", token);
		
		//this.tykRestClient.postRes(authAPI, uriVariables, params, extraHeaders, bodyJson.toString());
		//this.tykRestClient.postRes(authAPI, uriVariables, params, extraHeaders, bodyJson.toString().replace("\\/", "/"));
		ResponseEntity<String> result = this.tykRestClient.postRes(authAPI, uriVariables, params, token, bodyJson.toString().replace("\\/", "/"));
		if ( result != null ) {
			JSONParser parser = new JSONParser();
			try {
				JSONObject json = (JSONObject) parser.parse(result.getBody());
				String username = (String)json.get("username");
				return username;
			} catch (ParseException pe) {
				logger.debug("PE Exception : {}", pe.getMessage());
			}
		}

		return null;
	}
}
