package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserRoleListResponse implements Serializable{

		
	/**
	 * 
	 */
	private static final long serialVersionUID = 8818605631559441530L;
	/**
	 * 
	 */
	
	
	@JsonProperty("role_list")
	private List<UserRoleResponse> userRoleList;

	public List<UserRoleResponse> getUserRoleList() {
		return userRoleList;
	}

	public void setUserRoleList(List<UserRoleResponse> userRoleList) {
		this.userRoleList = userRoleList;
	}
   

}
