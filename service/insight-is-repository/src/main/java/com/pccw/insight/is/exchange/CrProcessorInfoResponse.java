package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrProcessorInfoResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 8954802213788240676L;

	@JsonProperty("login_name")
	private String loginName;

	@JsonProperty("first_name")
	private String firstName;
	@JsonProperty("last_name")
	private String lastName;
	@JsonProperty("nick_name")
	private String nickName;

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getNickName() {
		return nickName;
	}

	public void setNickName(String nickName) {
		this.nickName = nickName;
	}

}
