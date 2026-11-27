package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrDefaultCfoApproverResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2229578924193154365L;

	@JsonProperty("default_cfo_login")
	private String defaultCfoLogin;

	@JsonProperty("default_cfo_name")
	private String defaultCfoName;

	public String getDefaultCfoLogin() {
		return defaultCfoLogin;
	}

	public void setDefaultCfoLogin(String defaultCfoLogin) {
		this.defaultCfoLogin = defaultCfoLogin;
	}

	public String getDefaultCfoName() {
		return defaultCfoName;
	}

	public void setDefaultCfoName(String defaultCfoName) {
		this.defaultCfoName = defaultCfoName;
	}

}
