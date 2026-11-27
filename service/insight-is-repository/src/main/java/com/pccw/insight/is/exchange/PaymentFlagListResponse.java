package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentFlagListResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7780363336205779922L;

	
	@JsonProperty("payment_flag_list")
	private List<PaymentFlagResponse> paymentFlagList;


	public List<PaymentFlagResponse> getPaymentFlagList() {
		return paymentFlagList;
	}


	public void setPaymentFlagList(List<PaymentFlagResponse> paymentFlagList) {
		this.paymentFlagList = paymentFlagList;
	}

}
