package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrRegionCodeResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3163518449193937114L;

	@JsonProperty("region_code")
	private String regionCode;

	public String getRegionCode() {
		return regionCode;
	}

	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

}
