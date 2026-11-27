package com.pccw.insight.is.exchange;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ApVocherHeaderResponse implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5922964752126351220L;
	@JsonProperty("amt_net")
	private BigDecimal netAmount;
	@JsonProperty("amt_paid_to_date")
	private BigDecimal paidToDate;
	public BigDecimal getNetAmount() {
		return netAmount;
	}
	public void setNetAmount(BigDecimal netAmount) {
		this.netAmount = netAmount;
	}
	public BigDecimal getPaidToDate() {
		return paidToDate;
	}
	public void setPaidToDate(BigDecimal paidToDate) {
		this.paidToDate = paidToDate;
	}
}
