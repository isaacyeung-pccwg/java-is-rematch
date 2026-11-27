package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BatchPaymentListResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@JsonProperty(value = "disbursement_id_list")
	private List<BatchPaymentResponse> paymentList;

	public List<BatchPaymentResponse> getPaymentList() {
		return paymentList;
	}

	public void setPaymentList(List<BatchPaymentResponse> paymentList) {
		this.paymentList = paymentList;
	}
}
