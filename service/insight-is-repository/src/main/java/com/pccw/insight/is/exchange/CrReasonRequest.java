package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrReasonRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1565777527237982496L;

	@JsonProperty("cr_id")
	private int crId;
	@JsonProperty("reason")
	private String reason;
	
	public int getCrId() {
		return crId;
	}
	public void setCrId(int crId) {
		this.crId = crId;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
}
