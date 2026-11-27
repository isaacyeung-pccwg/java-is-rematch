package com.pccw.insight.is.report.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

public class InvoiceChargeItemResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -851375514230726581L;

	@JsonProperty("no")
	private String no;
	
	@JsonProperty("approver")
	private String approver;
	
	@JsonProperty("po_no")
	private String poNo;
	
	@JsonProperty("code")
	private String code;
	
	@JsonProperty("description")
	private String description;
	
	@JsonProperty("period_from")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date periodFrom;
	
	@JsonProperty("period_to")
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
	private Date periodTo;
	
	@JsonProperty("charge_amount")
	private Double chargeAmount;
	
	@JsonProperty("charge_amount_usd")
	private Double chargeAmountUSD;
	
	@JsonProperty("paid_amount")
	private Double paidAmount;
	
	@JsonProperty("paid_amount_usd")
	private Double paidAmountUSD;
	
	@JsonProperty("withhold_amount")
	private Double withholdAmount;
	
	@JsonProperty("withhold_amount_usd")
	private Double withholdAmountUSD;
	
	@JsonProperty("cn_offset_amount")
	private Double cnOffsetAmount;
	
	@JsonProperty("cnOffset_amount_usd")
	private Double cnOffsetAmountUSD;
	
	@JsonProperty("payment_amount")
	private Double paymentAmount;
	
	@JsonProperty("payment_amount_usd")
	private Double paymentAmountUSD;
	
	@JsonProperty("status")
	private String status;	
	
	@JsonProperty("vo_dm_no")
	private String voDMNo;
	
	public String getNo() {
		return no;
	}
	public void setNo(String no) {
		this.no = no;
	}
	public String getApprover() {
		return approver;
	}
	public void setApprover(String approver) {
		this.approver = approver;
	}
	public String getPoNo() {
		return poNo;
	}
	public void setPoNo(String poNo) {
		this.poNo = poNo;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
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
	public Double getChargeAmount() {
		return chargeAmount;
	}
	public void setChargeAmount(Double chargeAmount) {
		this.chargeAmount = chargeAmount;
	}
	public Double getPaidAmount() {
		return paidAmount;
	}
	public void setPaidAmount(Double paidAmount) {
		this.paidAmount = paidAmount;
	}
	public Double getWithholdAmount() {
		return withholdAmount;
	}
	public void setWithholdAmount(Double withholdAmount) {
		this.withholdAmount = withholdAmount;
	}
	public Double getCnOffsetAmount() {
		return cnOffsetAmount;
	}
	public void setCnOffsetAmount(Double cnOffsetAmount) {
		this.cnOffsetAmount = cnOffsetAmount;
	}
	public Double getPaymentAmount() {
		return paymentAmount;
	}
	public void setPaymentAmount(Double paymentAmount) {
		this.paymentAmount = paymentAmount;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getVoDMNo() {
		return voDMNo;
	}
	public void setVoDMNo(String voDMNo) {
		this.voDMNo = voDMNo;
	}
	public Double getChargeAmountUSD() {
		return chargeAmountUSD;
	}
	public void setChargeAmountUSD(Double chargeAmountUSD) {
		this.chargeAmountUSD = chargeAmountUSD;
	}
	public Double getPaidAmountUSD() {
		return paidAmountUSD;
	}
	public void setPaidAmountUSD(Double paidAmountUSD) {
		this.paidAmountUSD = paidAmountUSD;
	}
	public Double getWithholdAmountUSD() {
		return withholdAmountUSD;
	}
	public void setWithholdAmountUSD(Double withholdAmountUSD) {
		this.withholdAmountUSD = withholdAmountUSD;
	}
	public Double getCnOffsetAmountUSD() {
		return cnOffsetAmountUSD;
	}
	public void setCnOffsetAmountUSD(Double cnOffsetAmountUSD) {
		this.cnOffsetAmountUSD = cnOffsetAmountUSD;
	}
	public Double getPaymentAmountUSD() {
		return paymentAmountUSD;
	}
	public void setPaymentAmountUSD(Double paymentAmountUSD) {
		this.paymentAmountUSD = paymentAmountUSD;
	}	
}
