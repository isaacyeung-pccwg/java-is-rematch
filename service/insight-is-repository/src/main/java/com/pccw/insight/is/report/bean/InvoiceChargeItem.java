package com.pccw.insight.is.report.bean;

import java.util.Date;

public class InvoiceChargeItem {
	private String no;
	private String approver;
	private String poNo;
	private String code;
	private String description;	
	private Date periodFrom;
	private Date periodTo;
	private Double chargeAmount;
	private Double chargeAmountUSD;
	private Double paidAmount;
	private Double paidAmountUSD;
	private Double withholdAmount;
	private Double withholdAmountUSD;
	private Double cnOffsetAmount;
	private Double cnOffsetAmountUSD;
	private Double paymentAmount;
	private Double paymentAmountUSD;
	private String status;	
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
