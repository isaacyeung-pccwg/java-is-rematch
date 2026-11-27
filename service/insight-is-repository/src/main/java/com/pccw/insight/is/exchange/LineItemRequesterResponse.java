package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LineItemRequesterResponse implements Serializable{

	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 689645908506125894L;

	@JsonProperty("login")
	private String login;	
	
	@JsonProperty("last_name")
	private String lastName;
	
	@JsonProperty("first_name")
	private String firstName;
	
	@JsonProperty("nickname")
	private String nickname;

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getNickname() {
		return nickname;
	}

	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	
	
			
}
