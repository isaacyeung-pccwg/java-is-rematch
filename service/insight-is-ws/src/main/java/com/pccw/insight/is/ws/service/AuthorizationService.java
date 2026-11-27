package com.pccw.insight.is.ws.service;

public interface AuthorizationService {
	String isAuthorized(String method, String uri, String userId) throws Exception;
}
