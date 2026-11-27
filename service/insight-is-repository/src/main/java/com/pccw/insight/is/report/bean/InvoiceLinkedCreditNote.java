package com.pccw.insight.is.report.bean;


public class InvoiceLinkedCreditNote {
	private String creditType;
	private String isId;
	private String invoiceNo;
	private String itemDescription;
	private String currency;
	private Double creditAmount;
	private Double creditAmountUSD;	
	private String status;	
	private String dbNo;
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
