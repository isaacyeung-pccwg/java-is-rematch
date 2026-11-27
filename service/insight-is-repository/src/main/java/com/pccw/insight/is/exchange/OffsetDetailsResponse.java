package com.pccw.insight.is.exchange;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OffsetDetailsResponse implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@JsonProperty("cheque_id")
	private int chequeId;
	@JsonProperty("offset_amount")
	private Double offsetAmount;
	@JsonProperty("debtor_id")
	private int debtorId;
	@JsonProperty("offset_to")
	private String offsetTo;
	public int getChequeId() {
		return chequeId;
	}
	public void setChequeId(int chequeId) {
		this.chequeId = chequeId;
	}
	public Double getOffsetAmount() {
		return offsetAmount;
	}
	public void setOffsetAmount(Double offsetAmount) {
		this.offsetAmount = offsetAmount;
	}
	public int getDebtorId() {
		return debtorId;
	}
	public void setDebtorId(int debtorId) {
		this.debtorId = debtorId;
	}
	public String getOffsetTo() {
		return offsetTo;
	}
	public void setOffsetTo(String offsetTo) {
		this.offsetTo = offsetTo;
	}
	

}
