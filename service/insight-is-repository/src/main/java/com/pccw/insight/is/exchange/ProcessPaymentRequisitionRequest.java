package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ProcessPaymentRequisitionRequest implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -4154852818520739555L;

	@JsonProperty("cr_list")
	private List<PaymentProcessRequest> paymentProcessList = new ArrayList<PaymentProcessRequest>();

	public List<PaymentProcessRequest> getPaymentProcessList() {
		return paymentProcessList;
	}

	public void setPaymentProcessList(List<PaymentProcessRequest> paymentProcessList) {
		this.paymentProcessList = paymentProcessList;
	}
}
