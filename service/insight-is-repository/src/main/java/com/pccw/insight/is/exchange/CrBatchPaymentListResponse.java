package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class CrBatchPaymentListResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8441089176975885696L;
	@JsonProperty("payment_ref_result")
	private List<CrBatchPaymentResponse> paymentRefResult;

	public List<CrBatchPaymentResponse> getPaymentRefResult() {
		return paymentRefResult;
	}

	public void setPaymentRefResult(List<CrBatchPaymentResponse> paymentRefResult) {
		this.paymentRefResult = paymentRefResult;
	}

}
