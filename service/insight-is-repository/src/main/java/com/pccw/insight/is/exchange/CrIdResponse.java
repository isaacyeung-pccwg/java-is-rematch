package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CrIdResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1565777527237982496L;

	@JsonProperty("cr_id")
	private int crId;
	public int getCrId() {
		return crId;
	}
	public void setCrId(int crId) {
		this.crId = crId;
	}
}
