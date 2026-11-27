package com.pccw.insight.is.report.bean;

import java.util.Date;

public class InvoiceCreditNote {
	private String no;
	private String description;	
	private Date periodFrom;
	private Date periodTo;
	private Double creditAmount;	
	private Double creditAmountUSD;
	private Double forTotalCreditAmount;
	private Double forTotalCreditAmountUSD;
	private String status;
	private String dBNo;
	private String creditType;	
	private Double appliedAmount;
	private Double appliedAmountUSD;
	private Double forTotalAppliedAmount;
	private Double forTotalAppliedAmountUSD;	
	private String originalIsId;
	private String originalInvoiceNo;
	private String originalItemNo;
	private String originalItemStatus;
	private String originalCostItemId;
	private String voNo;
	private String DISBNo;
	public String getNo() {
		return no;
	}
	public void setNo(String no) {
		this.no = no;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Date getPeriodFrom() {
		return periodFrom;
	}
	public void setPeriodFrom(Date periodFrom) {
		this.periodFrom = periodFrom;
	}
	public Date getPeriodTo() {
		return periodTo;
	}
	public void setPeriodTo(Date periodTo) {
		this.periodTo = periodTo;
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
	public String getdBNo() {
		return dBNo;
	}
	public void setdBNo(String dBNo) {
		this.dBNo = dBNo;
	}
	public String getCreditType() {
		return creditType;
	}
	public void setCreditType(String creditType) {
		this.creditType = creditType;
	}
	public Double getAppliedAmount() {
		return appliedAmount;
	}
	public void setAppliedAmount(Double appliedAmount) {
		this.appliedAmount = appliedAmount;
	}
	public String getOriginalIsId() {
		return originalIsId;
	}
	public void setOriginalIsId(String originalIsId) {
		this.originalIsId = originalIsId;
	}
	public String getOriginalInvoiceNo() {
		return originalInvoiceNo;
	}
	public void setOriginalInvoiceNo(String originalInvoiceNo) {
		this.originalInvoiceNo = originalInvoiceNo;
	}
	public String getOriginalItemNo() {
		return originalItemNo;
	}
	public void setOriginalItemNo(String originalItemNo) {
		this.originalItemNo = originalItemNo;
	}
	public String getOriginalItemStatus() {
		return originalItemStatus;
	}
	public void setOriginalItemStatus(String originalItemStatus) {
		this.originalItemStatus = originalItemStatus;
	}
	public String getOriginalCostItemId() {
		return originalCostItemId;
	}
	public void setOriginalCostItemId(String originalCostItemId) {
		this.originalCostItemId = originalCostItemId;
	}
	public String getVoNo() {
		return voNo;
	}
	public void setVoNo(String voNo) {
		this.voNo = voNo;
	}
	public String getDISBNo() {
		return DISBNo;
	}
	public void setDISBNo(String dISBNo) {
		DISBNo = dISBNo;
	}
	public Double getCreditAmountUSD() {
		return creditAmountUSD;
	}
	public void setCreditAmountUSD(Double creditAmountUSD) {
		this.creditAmountUSD = creditAmountUSD;
	}
	public Double getAppliedAmountUSD() {
		return appliedAmountUSD;
	}
	public void setAppliedAmountUSD(Double appliedAmountUSD) {
		this.appliedAmountUSD = appliedAmountUSD;
	}
	public Double getForTotalCreditAmount() {
		return forTotalCreditAmount;
	}
	public void setForTotalCreditAmount(Double forTotalCreditAmount) {
		this.forTotalCreditAmount = forTotalCreditAmount;
	}
	public Double getForTotalCreditAmountUSD() {
		return forTotalCreditAmountUSD;
	}
	public void setForTotalCreditAmountUSD(Double forTotalCreditAmountUSD) {
		this.forTotalCreditAmountUSD = forTotalCreditAmountUSD;
	}
	public Double getForTotalAppliedAmount() {
		return forTotalAppliedAmount;
	}
	public void setForTotalAppliedAmount(Double forTotalAppliedAmount) {
		this.forTotalAppliedAmount = forTotalAppliedAmount;
	}
	public Double getForTotalAppliedAmountUSD() {
		return forTotalAppliedAmountUSD;
	}
	public void setForTotalAppliedAmountUSD(Double forTotalAppliedAmountUSD) {
		this.forTotalAppliedAmountUSD = forTotalAppliedAmountUSD;
	}	
}
