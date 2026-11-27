package com.pccw.insight.is.report.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceLinkedCreditNoteResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -178413825865891204L;
	
	@JsonProperty("credit_type")
	private String creditType;
	
	@JsonProperty("is_id")
	private String isId;
	
	@JsonProperty("invoice_no")
	private String invoiceNo;
	
	@JsonProperty("item_description")
	private String itemDescription;
	
	@JsonProperty("currency")
	private String currency;
	
	@JsonProperty("credit_amount")
	private Double creditAmount;
	
	@JsonProperty("credit_amount_usd")
	private Double creditAmountUSD;
	
	@JsonProperty("status")
	private String status;	
	
	@JsonProperty("db_no")
	private String dbNo;
	
	@JsonProperty("original_is_id")
	private String originalIsId;

	public String getCreditType() {
		return creditType;
	}
	public void setCreditType(String creditType) {
		this.creditType = creditType;
	}
	public String getIsId() {
		return isId;
	}
	public void setIsId(String isId) {
		this.isId = isId;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getItemDescription() {
		return itemDescription;
	}
	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Double getCreditAmount() {
		return creditAmount;
	}
	public void setCreditAmount(Double creditAmount) {
		this.creditAmount = creditAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getDbNo() {
		return dbNo;
	}
	public void setDbNo(String dbNo) {
		this.dbNo = dbNo;
	}
	public String getOriginalIsId() {
		return originalIsId;
	}
	public void setOriginalIsId(String originalIsId) {
		this.originalIsId = originalIsId;
	}
	public Double getCreditAmountUSD() {
		return creditAmountUSD;
	}
	public void setCreditAmountUSD(Double creditAmountUSD) {
		this.creditAmountUSD = creditAmountUSD;
	}	
}
