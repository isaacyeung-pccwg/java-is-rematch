package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserFuncGrpRegionResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9212005320720386668L;
	
	@JsonProperty("region")
	private String region;

	public UserFuncGrpRegionResponse() {
		super();
		// TODO Auto-generated constructor stub
	} 

	public UserFuncGrpRegionResponse(String region) {
		super();
		this.region = region;
	} 

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	} 

}
