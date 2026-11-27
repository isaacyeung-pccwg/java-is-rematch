package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentProcessorListResponse implements Serializable{

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6190666739147916498L;
	
	@JsonProperty("payment_processors")
	private List<UserCommonResponse> paymentProcessors;

	public List<UserCommonResponse> getPaymentProcessors() {
		return paymentProcessors;
	}

	public void setPaymentProcessors(List<UserCommonResponse> paymentProcessors) {
		this.paymentProcessors = paymentProcessors;
	}

}
