package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SignedCompanyDefaultValueResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2409689218573128524L;
	
	@JsonProperty("default_gl_code")
	private String defaultGlCode;
	
	@JsonProperty("default_ispp")
	private String defaultIspp;
	
	@JsonProperty("default_isvp")
	private String defaultIsvp;

	public String getDefaultGlCode() {
		return defaultGlCode;
	}

	public void setDefaultGlCode(String defaultGlCode) {
		this.defaultGlCode = defaultGlCode;
	}

	public String getDefaultIspp() {
		return defaultIspp;
	}

	public void setDefaultIspp(String defaultIspp) {
		this.defaultIspp = defaultIspp;
	}

	public String getDefaultIsvp() {
		return defaultIsvp;
	}

	public void setDefaultIsvp(String defaultIsvp) {
		this.defaultIsvp = defaultIsvp;
	}

}
