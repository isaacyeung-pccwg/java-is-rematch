package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProcessCancelCrRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8778884978844081687L;

	@JsonProperty("cr_id")
	private int crId;

	public int getCrId() {
		return crId;
	}

	public void setCrId(int crId) {
		this.crId = crId;
	}
	
}
