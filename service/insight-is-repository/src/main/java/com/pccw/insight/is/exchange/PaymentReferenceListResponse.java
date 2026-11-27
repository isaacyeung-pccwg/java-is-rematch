package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentReferenceListResponse implements Serializable{

	private static final long serialVersionUID = -6736120213385078822L;

	@JsonProperty("payment_reference_list")
	private List<PaymentReferenceResponse> paymentReferenceList;
	
	@JsonProperty("total_disb_count")
	private int disbCount;
	
	@JsonProperty("total_disb_amount")
	private BigDecimal totalDisbAmount;
	
	@JsonProperty("error_count")
	private int errorCount;


	public List<PaymentReferenceResponse> getPaymentReferenceList() {
		return paymentReferenceList;
	}

	public void setPaymentReferenceList(List<PaymentReferenceResponse> paymentReferenceList) {
		this.paymentReferenceList = paymentReferenceList;
	}

	public int getDisbCount() {
		return disbCount;
	}

	public void setDisbCount(int disbCount) {
		this.disbCount = disbCount;
	}

	public BigDecimal getTotalDisbAmount() {
		return totalDisbAmount;
	}

	public void setTotalDisbAmount(BigDecimal totalDisbAmount) {
		this.totalDisbAmount = totalDisbAmount;
	}

	public int getErrorCount() {
		return errorCount;
	}

	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
}
