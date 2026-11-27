package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentRoleResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5029686521810817938L;
	@JsonProperty("sequence")
	private String sequence;
	@JsonProperty("code_value")
	private String codeValue;
	@JsonProperty("role")
	private String role;
	@JsonProperty("region")
	private String region;
	@JsonProperty("filter1")
	private String filter;
	public String getSequence() {
		return sequence;
	}
	public void setSequence(String sequence) {
		this.sequence = sequence;
	}
	public String getCodeValue() {
		return codeValue;
	}
	public void setCodeValue(String codeValue) {
		this.codeValue = codeValue;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getRegion() {
		return region;
	}
	public void setRegion(String region) {
		this.region = region;
	}
	public String getFilter() {
		return filter;
	}
	public void setFilter(String filter) {
		this.filter = filter;
	}
	

}
