package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrDefaultCeoApproverResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3206346401720230067L;

	@JsonProperty("default_ceo_login")
	private String defaultCeoLogin;

	@JsonProperty("default_ceo_name")
	private String defaultCeoName;

	public String getDefaultCeoLogin() {
		return defaultCeoLogin;
	}

	public void setDefaultCeoLogin(String defaultCeoLogin) {
		this.defaultCeoLogin = defaultCeoLogin;
	}

	public String getDefaultCeoName() {
		return defaultCeoName;
	}

	public void setDefaultCeoName(String defaultCeoName) {
		this.defaultCeoName = defaultCeoName;
	}

}
