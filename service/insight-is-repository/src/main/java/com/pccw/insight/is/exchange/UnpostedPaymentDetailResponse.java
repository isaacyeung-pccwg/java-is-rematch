package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UnpostedPaymentDetailResponse implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = -1669287697983257789L;
	@JsonProperty("apply_to_num")
	private String applyToNum;
	@JsonProperty("applied_amount")
	private BigDecimal amount;
	@JsonProperty("voucher_amount")
	private BigDecimal voucherAmount;
	@JsonProperty("currency_code")
	private String natCurCode;
	public String getApplyToNum() {
		return applyToNum;
	}
	public void setApplyToNum(String applyToNum) {
		this.applyToNum = applyToNum;
	}
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public BigDecimal getVoucherAmount() {
		return voucherAmount;
	}
	public void setVoucherAmount(BigDecimal voucherAmount) {
		this.voucherAmount = voucherAmount;
	}
	public String getNatCurCode() {
		return natCurCode;
	}
	public void setNatCurCode(String natCurCode) {
		this.natCurCode = natCurCode;
	}
	
}
