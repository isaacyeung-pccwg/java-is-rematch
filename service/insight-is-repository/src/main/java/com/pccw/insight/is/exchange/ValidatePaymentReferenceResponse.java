package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ValidatePaymentReferenceResponse implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 4443845291704680228L;

	@JsonProperty("error_count")
	private int errorCount;
	
	@JsonProperty("total_disb_amount")
	private Double totalAmount;
	
	@JsonProperty("total_disb_count")
	private int totalCount;
	
	@JsonProperty("payment_reference_list")
	private List<ValidatePaymentResponse> validatePaymentList;

	public int getErrorCount() {
		return errorCount;
	}

	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}

	public List<ValidatePaymentResponse> getValidatePaymentList() {
		return validatePaymentList;
	}

	public void setValidatePaymentList(List<ValidatePaymentResponse> validatePaymentList) {
		this.validatePaymentList = validatePaymentList;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public int getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(int totalCount) {
		this.totalCount = totalCount;
	}

}
