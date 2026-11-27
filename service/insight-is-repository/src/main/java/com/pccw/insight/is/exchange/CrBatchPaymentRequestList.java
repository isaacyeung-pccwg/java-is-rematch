package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrBatchPaymentRequestList implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6432225458277589752L;

	@JsonProperty("type")
	private String type;

	@JsonProperty("payment_ref")
	private List<CrBatchPaymentRequest> paymentRef;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public List<CrBatchPaymentRequest> getPaymentRef() {
		return paymentRef;
	}

	public void setPaymentRef(List<CrBatchPaymentRequest> paymentRef) {
		this.paymentRef = paymentRef;
	}

}
