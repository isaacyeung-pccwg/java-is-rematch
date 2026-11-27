package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentProcessRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 650320316639883008L;
	@JsonProperty("cr_id")
	private int crId;

	public int getCrId() {
		return crId;
	}

	public void setCrId(int crId) {
		this.crId = crId;
	}
}
