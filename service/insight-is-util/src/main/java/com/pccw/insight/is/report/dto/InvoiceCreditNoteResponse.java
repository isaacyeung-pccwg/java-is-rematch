package com.pccw.insight.is.report.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceCreditNoteResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3299441690147792062L;

	@JsonProperty("no")
	private String no;
	
	@JsonProperty("description")
	private String description;
	
	@JsonProperty("period_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date periodFrom;
	
	@JsonProperty("period_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date periodTo;
	
	@JsonProperty("credit_amount")
	private Double creditAmount;
	
	@JsonProperty("credit_amount_usd")
	private Double creditAmountUSD;
	
	@JsonProperty("for_total_credit_amount")
	private Double forTotalCreditAmount;
	
	@JsonProperty("for_total_credit_amount_usd")
	private Double forTotalCreditAmountUSD;
	
	@JsonProperty("status")
	private String status;
	
	@JsonProperty("db_no")
	private String dBNo;
	
	@JsonProperty("credit_type")
	private String creditType;
	
	@JsonProperty("applied_amount")
	private Double appliedAmount;
	
	@JsonProperty("applied_amount_usd")
	private Double appliedAmountUSD;
	
	@JsonProperty("for_total_applied_amount")
	private Double forTotalAppliedAmount;
	
	@JsonProperty("for_total_applied_amount_usd")
	private Double forTotalAppliedAmountUSD;
	
	@JsonProperty("original_is_id")
	private String originalIsId;
	
	@JsonProperty("original_invoice_no")
	private String originalInvoiceNo;
	
	@JsonProperty("original_item_no")
	private String originalItemNo;
	
	@JsonProperty("original_item_status")
	private String originalItemStatus;
	
	@JsonProperty("original_cost_item_id")
	private String originalCostItemId;
	
	@JsonProperty("vo_no")
	private String voNo;
	
	@JsonProperty("disb_no")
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
