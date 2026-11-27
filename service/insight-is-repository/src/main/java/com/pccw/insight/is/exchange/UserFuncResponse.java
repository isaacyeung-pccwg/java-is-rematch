package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserFuncResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 3728511008591241048L;
	
	@JsonProperty("function")
	private String function;
	
	@JsonProperty("groups")
	private List<UserFuncGrpResponse> groups;

	public UserFuncResponse() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getFunction() {
		return function;
	}

	public void setFunction(String function) {
		this.function = function;
	}

	public List<UserFuncGrpResponse> getGroups() {
		return groups;
	}

	public void setGroups(List<UserFuncGrpResponse> groups) {
		this.groups = groups;
	}  
}
