package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PaymentVoucherList implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2919921464219634969L;

	@JsonProperty("voucher_number")
	private String voucherNumber;
	
	@JsonProperty("voucher_message")
	private String voucherMessage;
	
	@JsonProperty("apply_currency")
	private String applyCurrency;
	
	@JsonProperty("apply_amount")
	private Double applyAmount;

	public String getVoucherNumber() {
		return voucherNumber;
	}

	public void setVoucherNumber(String voucherNumber) {
		this.voucherNumber = voucherNumber;
	}

	public String getVoucherMessage() {
		return voucherMessage;
	}

	public void setVoucherMessage(String voucherMessage) {
		this.voucherMessage = voucherMessage;
	}

	public String getApplyCurrency() {
		return applyCurrency;
	}

	public void setApplyCurrency(String applyCurrency) {
		this.applyCurrency = applyCurrency;
	}

	public Double getApplyAmount() {
		return applyAmount;
	}

	public void setApplyAmount(Double applyAmount) {
		this.applyAmount = applyAmount;
	}

}
