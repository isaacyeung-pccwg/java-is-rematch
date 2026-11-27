package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

public class InvLineDetailDTO implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -3475633270252742462L;

	private int id;
	private String pRRequester;
	private String description;
	private BigDecimal invAmount;
	private BigDecimal chargeQty; 
	private Timestamp periodFrom;
	private Timestamp periodTo;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public BigDecimal getInvAmount() {
		return invAmount;
	}
	public void setInvAmount(BigDecimal invAmount) {
		this.invAmount = invAmount;
	}
	public BigDecimal getChargeQty() {
		return chargeQty;
	}
	public void setChargeQty(BigDecimal chargeQty) {
		this.chargeQty = chargeQty;
	}
	public Timestamp getPeriodFrom() {
		return periodFrom;
	}
	public void setPeriodFrom(Timestamp periodFrom) {
		this.periodFrom = periodFrom;
	}
	public Timestamp getPeriodTo() {
		return periodTo;
	}
	public void setPeriodTo(Timestamp periodTo) {
		this.periodTo = periodTo;
	}
	public String getpRRequester() {
		return pRRequester;
	}
	public void setpRRequester(String pRRequester) {
		this.pRRequester = pRRequester;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
}
