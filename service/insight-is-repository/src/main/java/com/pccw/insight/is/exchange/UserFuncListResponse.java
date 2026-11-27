package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserFuncListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7655640847439910631L;
	
	@JsonProperty("functions")
	private List<UserFuncResponse> functions;

	public UserFuncListResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public List<UserFuncResponse> getFunctions() {
		return functions;
	}

	public void setFunctions(List<UserFuncResponse> functions) {
		this.functions = functions;
	} 
}
