package com.pccw.insight.is.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentDetailDTO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5912371526351220L;



	
	@JsonProperty("apply_to_num")
	private String applyToNum;
	
	@JsonProperty("amount_applied")
	private Double appliedAmount;
	
	@JsonProperty("voucher_amount")
	private Double voucherAmount ;
	
	@JsonProperty("currency")
	private String currency;

	public String getApplyToNum() {
		return applyToNum;
	}

	public void setApplyToNum(String applyToNum) {
		this.applyToNum = applyToNum;
	}

	

	public Double getAppliedAmount() {
		return appliedAmount;
	}

	public void setAppliedAmount(Double appliedAmount) {
		this.appliedAmount = appliedAmount;
	}

	public Double getVoucherAmount() {
		return voucherAmount;
	}

	public void setVoucherAmount(Double voucherAmount) {
		this.voucherAmount = voucherAmount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency= currency;
	}
	
	
	
	



}
