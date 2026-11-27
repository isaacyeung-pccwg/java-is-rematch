package com.pccw.insight.is.dto;

import java.io.Serializable;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MatchedCostItemHandshakeDTO implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1190166228745936994L;
	
	private  Integer id;
	private  BigDecimal amount;
	private  String glCode;
	private  Integer voucherLine;
	private  Integer costItemID;	
	private Integer originalInvoiceId;	
	private Integer originalInvLineId;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	
	public BigDecimal getAmount() {
		return amount;
	}
	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}
	public String getGlCode() {
		return glCode;
	}
	public void setGlCode(String glCode) {
		this.glCode = glCode;
	}
	public Integer getVoucherLine() {
		return voucherLine;
	}
	public void setVoucherLine(Integer voucherLine) {
		this.voucherLine = voucherLine;
	}
	public Integer getCostItemID() {
		return costItemID;
	}
	public void setCostItemID(Integer costItemID) {
		this.costItemID = costItemID;
	}
	public Integer getOriginalInvoiceId() {
		return originalInvoiceId;
	}
	public void setOriginalInvoiceId(Integer originalInvoiceId) {
		this.originalInvoiceId = originalInvoiceId;
	}
	public Integer getOriginalInvLineId() {
		return originalInvLineId;
	}
	public void setOriginalInvLineId(Integer originalInvLineId) {
		this.originalInvLineId = originalInvLineId;
	}


	
	
}
