package com.pccw.insight.is.dto;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class VoucherDetailDTO {

	@JsonProperty("voucher_number")
	private String voucherNumber;
	@JsonProperty("apply_amount")
	private BigDecimal applyAmount;
	@JsonProperty("voucher_amount")
	private BigDecimal voucherAmount;
	@JsonProperty("voucher_message")
	private String voucherMessage;
	@JsonProperty("apply_currency")
	private String voucherCurrency;
	public String getVoucherNumber() {
		return voucherNumber;
	}
	public void setVoucherNumber(String voucherNumber) {
		this.voucherNumber = voucherNumber;
	}
	public BigDecimal getVoucherAmount() {
		return voucherAmount;
	}
	public void setVoucherAmount(BigDecimal voucherAmount) {
		this.voucherAmount = voucherAmount;
	}
	public String getVoucherMessage() {
		return voucherMessage;
	}
	public void setVoucherMessage(String voucherMessage) {
		this.voucherMessage = voucherMessage;
	}
	public String getVoucherCurrency() {
		return voucherCurrency;
	}
	public void setVoucherCurrency(String voucherCurrency) {
		this.voucherCurrency = voucherCurrency;
	}
	public BigDecimal getApplyAmount() {
		return applyAmount;
	}
	public void setApplyAmount(BigDecimal applyAmount) {
		this.applyAmount = applyAmount;
	}
}
