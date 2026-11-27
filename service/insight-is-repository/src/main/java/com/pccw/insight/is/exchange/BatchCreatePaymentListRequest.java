package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BatchCreatePaymentListRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 674409801589450167L;
	@JsonProperty(value = "disbursement_record_list",required = true)
	private List<BatchCreatePaymentRequest> paymentList;

	public List<BatchCreatePaymentRequest> getPaymentList() {
		return paymentList;
	}

	public void setPaymentList(List<BatchCreatePaymentRequest> paymentList) {
		this.paymentList = paymentList;
	}
	
}
