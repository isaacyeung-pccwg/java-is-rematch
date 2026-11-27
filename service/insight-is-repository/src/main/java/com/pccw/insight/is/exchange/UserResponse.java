package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2332669583858034352L;

	/**
	 * 
	 */
	
	/**
	 * 
	 */
	
	@JsonProperty("user_login")
	private String userLogin;
	
	@JsonProperty("user_name")
	private String userName;

	public String getUserLogin() {
		return userLogin;
	}

	public void setUserLogin(String userLogin) {
		this.userLogin = userLogin;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	
	
}
