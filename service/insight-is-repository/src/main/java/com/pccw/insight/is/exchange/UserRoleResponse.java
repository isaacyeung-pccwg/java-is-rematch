package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserRoleResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -4795896856108208949L;
	/**
	 * 
	 */
	
	@JsonProperty("role")
	private String userRole;
	
	@JsonProperty("users")
	private List<UserResponse> userList;
	
	public String getUserRole() {
		return userRole;
	}

	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}

	public List<UserResponse> getUserList() {
		return userList;
	}

	public void setUserList(List<UserResponse> userList) {
		this.userList = userList;
	}
	
}
