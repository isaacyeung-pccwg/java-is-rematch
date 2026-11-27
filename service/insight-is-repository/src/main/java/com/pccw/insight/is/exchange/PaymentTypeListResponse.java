package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentTypeListResponse implements Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 620716082675211449L;
	@JsonProperty("payment_type_list")
	private List<PaymentTypeResponse> paymentTypeList;

	public List<PaymentTypeResponse> getPaymentTypeList() {
		return paymentTypeList;
	}

	public void setPaymentTypeList(List<PaymentTypeResponse> paymentTypeList) {
		this.paymentTypeList = paymentTypeList;
	}

}
