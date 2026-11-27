package com.pccw.insight.is.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BatchPaymentResponseDTO  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@JsonProperty(value = "disbursement_id")
	private int disbId;
	@JsonProperty(value = "payment_id")
	private int paymentId;
	public int getDisbId() {
		return disbId;
	}
	public void setDisbId(int disbId) {
		this.disbId = disbId;
	}
	public int getPaymentId() {
		return paymentId;
	}
	public void setPaymentId(int paymentId) {
		this.paymentId = paymentId;
	}
}
